package com.controller;

import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.ParkingDto;
import com.dto.VehicleDto;
import com.mapper.VehicleMapper;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.ParkingServcice;
import com.service.VehicleService;

@Service
public class ParkingController implements ParkingApi{

	@Autowired
	private ParkingServcice parkingService;
	
	@Autowired
	private VehicleService vehicleService;
	
	@Override
	public ParkingDto registerParkingLot(ParkingDto dto) {
		 parkingService.registerParking(dto);
	 	
		return null;
	}

	@Override
	public VehicleDto registerVehicle(@Valid VehicleDto dto) {
		  VehicleEntity saved = vehicleService.registerVehicle(VehicleMapper.toEntity(dto));
	      return VehicleMapper.toDTO(saved);
		
	}

	@Override
	public String checkIn(String lotId, String licensePlate) {
		  parkingService.checkInVehicle(lotId, licensePlate);
	        return "Vehicle " + licensePlate + " checked in to lot " + lotId;
	}

	@Override
	public String checkOut(String lotId, String licensePlate) {
		parkingService.checkOutVehicle(lotId, licensePlate);
	        return "Vehicle " + licensePlate + " checked out from lot " + lotId;
	}

	@Override
	public String getOccupancy(String lotId) {
		  ParkingEntity lot = parkingService.getParkingLot(lotId);
	        int available = lot.getCapacity() - lot.getOccupiedSpaces();
	        return "Lot " + lotId + ": " + lot.getOccupiedSpaces() + " occupied, " +
	                available + " available out of " + lot.getCapacity();
	}

	@Override
	public List<VehicleDto> getVehicles(String lotId) {
        List<VehicleEntity> vehicles = parkingService.getVehiclesInLot(lotId);
        return vehicles.stream()
                .map(VehicleMapper::toDTO)
                .collect(Collectors.toList());
    }

}
