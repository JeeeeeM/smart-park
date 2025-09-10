package com.mapper;

import com.dto.ParkingDto;
import com.repository.entity.ParkingEntity;

public class ParkingMapper {
	 public ParkingDto toDTO(ParkingEntity entity) {
	        if (entity == null) return null;

	        ParkingDto dto = new ParkingDto();
	        dto.setId(entity.getId());
	        dto.setLocation(entity.getLocation());
	        dto.setCapacity(entity.getCapacity());
	        dto.setOccupiedSpaces(entity.getOccupiedSpaces());
	        return dto;
	    }

	
	    public ParkingEntity toEntity(ParkingDto dto) {
	        if (dto == null) return null;

	        ParkingEntity entity = new ParkingEntity();
	        entity.setId(dto.getId());
	        entity.setLocation(dto.getLocation());
	        entity.setCapacity(dto.getCapacity());
	        entity.setOccupiedSpaces(dto.getOccupiedSpaces());
	        return entity;
	    }
	} 