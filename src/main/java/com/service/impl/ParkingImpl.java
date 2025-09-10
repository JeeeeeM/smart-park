package com.service.impl;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;

import com.dto.ParkingDto;
import com.mapper.ParkingMapper;
import com.repository.ParkingRepository;
import com.repository.VehicleRepository;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.ParkingServcice;

public class ParkingImpl implements ParkingServcice {
	@Autowired
	private ParkingRepository parkingRepository;

	@Autowired
	private VehicleRepository vehicleRepository;

	private final Map<String, Set<String>> lotVehicles = new HashMap<>();

	@Override
	public void registerParking(ParkingDto dto) {
		ParkingMapper mapper = new ParkingMapper();
		ParkingEntity entity = mapper.toEntity(dto);
		parkingRepository.save(entity);

	}

	@Override
	public void checkInVehicle(String lotId, String licensePlate) {
		ParkingEntity lot = parkingRepository.findById(lotId)
				.orElseThrow(() -> new EntityNotFoundException("Parking lot not found"));

		if (lot.getOccupiedSpaces() >= lot.getCapacity()) {
			throw new IllegalStateException("Parking lot is full");
		}

		VehicleEntity vehicle = vehicleRepository.findById(licensePlate)
				.orElseThrow(() -> new EntityNotFoundException("Vehicle not registered"));

		lotVehicles.values().forEach(vehicles -> {
			if (vehicles.contains(licensePlate)) {
				throw new IllegalStateException("Vehicle already parked in another lot");
			}
		});

		lot.setOccupiedSpaces(lot.getOccupiedSpaces() + 1);
		parkingRepository.save(lot);

		lotVehicles.computeIfAbsent(lotId, k -> new HashSet<>()).add(licensePlate);
	}

	@Override
	public void checkOutVehicle(String lotId, String licensePlate) {

	}

	@Override
	public ParkingEntity getParkingLot(String lotId) {

		return null;
	}

	@Override
	public List<VehicleEntity> getVehiclesInLot(String lotId) {

		return null;
	}

}
