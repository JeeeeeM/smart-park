package com.service.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.EntityNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.ParkingDto;
import com.exception.ResourceNotFoundException;
import com.exception.ValidationException;
import com.mapper.ParkingMapper;
import com.repository.ParkingRepository;
import com.repository.VehicleRepository;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.ParkingServcice;

@Service
public class ParkingImpl implements ParkingServcice {

	@Autowired
	private ParkingRepository parkingRepository;

	@Autowired
	private VehicleRepository vehicleRepository;
	
	private static final Logger logger = LoggerFactory.getLogger(ParkingServcice.class);

	private final Map<String, Set<String>> lotVehicles = new HashMap<>();

	@Override
	public void registerParking(ParkingDto dto) {
		logger.info("Entering Parking registration..");
		ParkingMapper mapper = new ParkingMapper();
		ParkingEntity entity = mapper.toEntity(dto);
		parkingRepository.save(entity);
		
		  logger.info("Parking lot [{}] successfully registered.", dto.getId());

	}

	@Override
	public void checkInVehicle(String lotId, String licensePlate) {
		logger.info("Entering check in vehicle {}");
		
		ParkingEntity lot = parkingRepository.findById(lotId)
				.orElseThrow(() -> {
					logger.error("\"Parking Lot is not registered\"");	
				return new ResourceNotFoundException("Parking Lot is not registered");
			
				});

		if (lot.getOccupiedSpaces() >= lot.getCapacity()) {
			logger.error("Parking "+lotId+"is full");
			throw new ValidationException("Parking "+lotId+"is full");
		}

		VehicleEntity vehicle = vehicleRepository.findById(licensePlate)
				.orElseThrow(() -> { 
					logger.error("Vehicle not registered");
					return new ResourceNotFoundException("Vehicle not registered");
						
				});

		boolean isVehicleAlreadyParked = lotVehicles.values().stream()
				.anyMatch(vehicles -> vehicles.contains(licensePlate));

		if (isVehicleAlreadyParked) {
			logger.error("Vehicle is already parked ");
			throw new ValidationException("Vehicle is already parked ") ;
		}

		lot.setOccupiedSpaces(lot.getOccupiedSpaces() + 1);
		parkingRepository.save(lot);

		lotVehicles.computeIfAbsent(lotId, id -> new HashSet<>()).add(licensePlate);
		  logger.info("Vehicle [{}] successfully checkin.", licensePlate);
	}

	@Override
	public void checkOutVehicle(String lotId, String licensePlate) {
		logger.info("Entering check-out of vehicles on lot");
		ParkingEntity lot = parkingRepository.findById(lotId)
				.orElseThrow(() ->{ 
					logger.error("Parking lot not found");
					return new ResourceNotFoundException("Parking lot not found");
					
				});

		Set<String> vehicles = lotVehicles.getOrDefault(lotId, Collections.emptySet());
		if (!vehicles.contains(licensePlate)) {
			logger .error("Vehicle is not parked in this lot");
			throw new ValidationException("Vehicle is not parked in this lot");
		}

		vehicles.remove(licensePlate);

		lot.setOccupiedSpaces(Math.max(0, lot.getOccupiedSpaces() - 1));
		parkingRepository.save(lot);
		logger.info("Vehicle [{}] successfully checkout.", licensePlate);
	}

	@Override
	public String getParkingLot(String lotId) {
		String response ; 
		logger.info("Entering retrieval of parking lot occupancies ");
		ParkingEntity occupancy = parkingRepository.findById(lotId)
				.orElseThrow(() ->  {
					logger.error("Parking lot not found");
					return new ResourceNotFoundException("Parking lot not found");
					
				});
		
		logger.info("Parking Lot [{}] occupancies is successfully retrieved.", lotId);
        int available = occupancy.getCapacity() - occupancy.getOccupiedSpaces();
        
		response = "Lot " + lotId + ": " + occupancy.getOccupiedSpaces() + " occupied, " +
        available + " available out of " + occupancy.getCapacity();
		return response ;
	}

	@Override
	public List<VehicleEntity> getVehiclesInLot(String lotId) {
		logger.info("Entering retrieval of vehicles on lot");
		Set<String> licensePlates = lotVehicles.getOrDefault(lotId, Collections.emptySet());
		if (licensePlates.isEmpty()) {
			logger.error("No Vehicle Parked on this Lot "+lotId);
			throw new ResourceNotFoundException("No Vehicle Parked on this Lot "+lotId);
		}
		logger.info("Parking Lot [{}] vehicles successfully retrieved.", lotId);
		return vehicleRepository.findAllById(licensePlates);

	}
}
