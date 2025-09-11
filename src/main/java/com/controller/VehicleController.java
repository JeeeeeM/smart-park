package com.controller;

import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.dto.VehicleDto;
import com.mapper.VehicleMapper;
import com.repository.entity.VehicleEntity;
import com.service.VehicleService;

@RestController
public class VehicleController implements VehicleApi {
	@Autowired
	private VehicleService vehicleService;

	@Override
	public List<VehicleDto> retrieveAllRegistered() {
		List<VehicleDto> response = vehicleService.retrieveAllVehicle();
		return response;
	}

	@Override
	public VehicleDto registerVehicle(@Valid VehicleDto dto) {
		VehicleMapper mapper = new VehicleMapper();
		VehicleEntity saved = vehicleService.registerVehicle(mapper.toEntity(dto));
		return mapper.toDTO(saved);

	}

	@Override
	public List<VehicleDto> getVehicles(String lotId) {
	VehicleMapper mapper = new VehicleMapper();
        List<VehicleEntity> vehicles = vehicleService.getVehiclesInLot(lotId);
        return vehicles.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
