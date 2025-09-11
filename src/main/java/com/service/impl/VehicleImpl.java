package com.service.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Entity;


import org.apache.catalina.mapper.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.dto.VehicleDto;
import com.exception.ResourceNotFoundException;
import com.exception.ValidationException;
import com.mapper.VehicleMapper;
import com.repository.VehicleRepository;
import com.repository.entity.VehicleEntity;
import com.service.VehicleService;

@Service 
public class VehicleImpl implements VehicleService{
	
	@Autowired
	private VehicleRepository vehicleRepository;
	
	private VehicleMapper mapper = new VehicleMapper();
	
	private static final Logger logger = LoggerFactory.getLogger(VehicleService.class);
	
	
	@Override
	public VehicleEntity registerVehicle(VehicleEntity entity) {
		
		logger.info("Entering registration of Vehicle " + entity.getLicensePlate());
		
		boolean existing = vehicleRepository.findAll().stream()
				.anyMatch(exists -> exists.getLicensePlate().equals(entity.getLicensePlate()));
		
		if(existing) {
			throw new ValidationException("Vehicle already exists.");
		}else {
		vehicleRepository.save(entity);
		logger.info("Vehicle [{}] is successfuly registered",entity.getLicensePlate());
		}
		return entity;
	}

	@Override
	public List<VehicleDto> retrieveAllVehicle() {
		List<VehicleEntity> entity = vehicleRepository.findAll(); 
		if (entity == null || entity.isEmpty()) {
			logger.error("No Registered vehicle");
			throw new ResourceNotFoundException("No Registered vehicle");
		}
		return mapper.toDtoList(entity);
	}
	  @Override
	    public List<VehicleEntity> getVehiclesInLot(String lotId) {
	        logger.info("Entering retrieval of vehicles in lot [{}]", lotId);

	        List<VehicleEntity> vehicles = vehicleRepository.findByParkingLotId(lotId);

	        if (vehicles == null || vehicles.isEmpty()) {
	            logger.error("No Vehicle Parked in Lot [{}]", lotId);
	            throw new ResourceNotFoundException("No Vehicle Parked in Lot " + lotId);
	        }

	        logger.info("Parking Lot [{}] vehicles successfully retrieved.", lotId);
	        return vehicles;
	    }

}
