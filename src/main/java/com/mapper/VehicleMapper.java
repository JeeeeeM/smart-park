package com.mapper;

import java.util.ArrayList;
import java.util.List;

import com.dto.VehicleDto;
import com.repository.entity.VehicleEntity;

public class VehicleMapper {
	   public VehicleDto toDTO(VehicleEntity entity) {

	        VehicleDto dto = new VehicleDto();
	        dto.setLicensePlate(entity.getLicensePlate());
	        dto.setType(entity.getType());
	        dto.setOwnerName(entity.getOwnerName());
	        return dto;
	    }

	    public VehicleEntity toEntity(VehicleDto dto) {
	   
	        VehicleEntity entity = new VehicleEntity();
	        entity.setLicensePlate(dto.getLicensePlate());
	        entity.setType(dto.getType());
	        entity.setOwnerName(dto.getOwnerName());
	        return entity;
	    }
	    
	    public List<VehicleDto> toDtoList(List<VehicleEntity> entity) {
	    	List<VehicleDto> dtoList = new ArrayList<>();
	    	for(VehicleEntity rd: entity ) {
	    		VehicleDto dto = new VehicleDto();
	    		dto.setLicensePlate(rd.getLicensePlate());
	    		dto.setOwnerName(rd.getOwnerName());
	    		dto.setType(rd.getType());
	    		dtoList.add(dto);
	    	}
			return dtoList;
		}
}
