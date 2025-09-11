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

    private ParkingMapper mapper = new ParkingMapper();

    @Override
    public void registerParking(ParkingDto dto) {
        logger.info("Entering Parking registration..");
        
        boolean exists = parkingRepository.findAll().stream()
                .anyMatch(existing -> existing.getId().equals(dto.getId())); 
     
        if (exists) {
            logger.error("Parking Lot [{}] is already registered.", dto.getId());
            throw new ValidationException("Parking Lot is already registered.");
        }
        ParkingEntity entity = mapper.toEntity(dto);
        
        parkingRepository.save(entity);

        logger.info("Parking lot [{}] successfully registered.", dto.getId());
    }

    @Override
    public void checkInVehicle(String lotId, String licensePlate) {
        logger.info("Entering check in vehicle [{}]", licensePlate);

        ParkingEntity parkingLot = parkingRepository.findById(lotId).orElseThrow(() -> {
            logger.error("Parking Lot [{}] is not registered", lotId);
            return new ResourceNotFoundException("Parking Lot is not registered");
        });

        if (parkingLot.getOccupiedSpaces() >= parkingLot.getCapacity()) {
            logger.error("Parking [{}] is full", lotId);
            throw new ValidationException("Parking " + lotId + " is full");
        }

        VehicleEntity vehicle = vehicleRepository.findById(licensePlate).orElseThrow(() -> {
            logger.error("Vehicle [{}] not registered", licensePlate);
            return new ResourceNotFoundException("Vehicle not registered");
        });

        if (vehicle.getParkingLot() != null) {
            logger.error("Vehicle [{}] is already parked in lot [{}]", licensePlate, vehicle.getParkingLot().getId());
            throw new ValidationException("Vehicle is already parked in another lot");
        }
        parkingLot.setOccupiedSpaces(parkingLot.getOccupiedSpaces() + 1);
        vehicle.setParkingLot(parkingLot);

        vehicleRepository.save(vehicle);
        parkingRepository.save(parkingLot);

        logger.info("Vehicle [{}] successfully checked in to lot [{}]", licensePlate, lotId);
    }

    @Override
    public void checkOutVehicle(String lotId, String licensePlate) {
        logger.info("Entering check-out of vehicle [{}] from lot [{}]", licensePlate, lotId);

        ParkingEntity parkingLot = parkingRepository.findById(lotId).orElseThrow(() -> {
            logger.error("Parking Lot [{}] not found", lotId);
            return new ResourceNotFoundException("Parking lot not found");
        });

        VehicleEntity vehicle = vehicleRepository.findById(licensePlate).orElseThrow(() -> {
            logger.error("Vehicle [{}] not registered", licensePlate);
            return new ResourceNotFoundException("Vehicle not registered");
        });

        if (vehicle.getParkingLot() == null || !vehicle.getParkingLot().getId().equals(lotId)) {
            logger.error("Vehicle [{}] is not parked in lot [{}]", licensePlate, lotId);
            throw new ValidationException("Vehicle is not parked in this lot");
        }


        vehicle.setParkingLot(null);
        parkingLot.setOccupiedSpaces(Math.max(0, parkingLot.getOccupiedSpaces() - 1));

        vehicleRepository.save(vehicle);
        parkingRepository.save(parkingLot);

        logger.info("Vehicle [{}] successfully checked out from lot [{}]", licensePlate, lotId);
    }

    @Override
    public String getParkingLot(String lotId) {
        logger.info("Entering retrieval of parking lot occupancies for lot [{}]", lotId);

        ParkingEntity occupancy = parkingRepository.findById(lotId).orElseThrow(() -> {
            logger.error("Parking lot [{}] not found", lotId);
            return new ResourceNotFoundException("Parking lot not found");
        });

        int available = occupancy.getCapacity() - occupancy.getOccupiedSpaces();

        return "ParkingLot " + lotId + ": " + occupancy.getOccupiedSpaces() + " occupied, "
                + available + " available out of " + occupancy.getCapacity();
    }

    @Override
    public List<ParkingDto> findAllParking() {
        logger.info("Entering retrieval of all registered parking lots");

        List<ParkingEntity> entity = parkingRepository.findAll();
        if (entity.isEmpty()) {
            throw new ResourceNotFoundException("No Registered Parking Found.");
        }
        return mapper.toDTOList(entity);
    }
}
