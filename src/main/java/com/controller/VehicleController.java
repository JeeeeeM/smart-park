package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.dto.VehicleDto;

import com.service.VehicleService;

@RestController
public class VehicleController implements VehicleApi {
	@Autowired
	private VehicleService vehicleService;
	
	@Override
	public List<VehicleDto> retrieveAllRegistered() {
		List<VehicleDto> response= vehicleService.retrieveAllVehicle();
		return response;
	}

}
