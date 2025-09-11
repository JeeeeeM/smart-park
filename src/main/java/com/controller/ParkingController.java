package com.controller;

import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.apache.catalina.mapper.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ParkingDto;
import com.dto.VehicleDto;
import com.mapper.VehicleMapper;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.ParkingServcice;
import com.service.VehicleService;

@RestController
public class ParkingController implements ParkingApi{

	@Autowired
	private ParkingServcice parkingService;
	
	
	@Override
	public String registerParkingLot(ParkingDto dto) {
		 parkingService.registerParking(dto);
	 	
		return "Parking is successfuly registered";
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
	
		  String response = parkingService.getParkingLot(lotId);
	
	        return response;
	}


	@Override
	public List<ParkingDto> retrieveAll() {
	List<ParkingDto> dto = parkingService.findAllParking();
		return dto;
	}



}
