package com.mapper;

import com.dto.VehicleDto;
import com.repository.entity.VehicleEntity;

public class VehicleMapper {
	   public static VehicleDto toDTO(VehicleEntity entity) {

	        VehicleDto dto = new VehicleDto();
	        dto.setLicensePlate(entity.getLicensePlate());
	        dto.setType(entity.getType());
	        dto.setOwnerName(entity.getOwnerName());
	        return dto;
	    }

	    public static VehicleEntity toEntity(VehicleDto dto) {
	   
	        VehicleEntity entity = new VehicleEntity();
	        entity.setLicensePlate(dto.getLicensePlate());
	        entity.setType(dto.getType());
	        entity.setOwnerName(dto.getOwnerName());
	        return entity;
	    }
}
