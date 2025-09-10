package com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dto.ParkingDto;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;

@Service
public interface ParkingServcice {

	 void registerParking(ParkingDto dto);

	void checkInVehicle(String lotId, String licensePlate);

	void checkOutVehicle(String lotId, String licensePlate);

	ParkingEntity getParkingLot(String lotId);

	List<VehicleEntity> getVehiclesInLot(String lotId);

}
