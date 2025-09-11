package com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dto.VehicleDto;
import com.repository.entity.VehicleEntity;

@Service
public interface VehicleService {

	VehicleEntity registerVehicle(VehicleEntity entity);

	List<VehicleDto> retrieveAllVehicle();
	
	List<VehicleEntity> getVehiclesInLot(String lotId);

}
