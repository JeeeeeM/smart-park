package com.mapper;

import java.util.ArrayList;
import java.util.List;

import com.dto.ParkingDto;
import com.repository.entity.ParkingEntity;

import javassist.expr.NewArray;

public class ParkingMapper {
	public ParkingDto toDTO(ParkingEntity entity) {
		if (entity == null)
			return null;

		ParkingDto dto = new ParkingDto();
		dto.setId(entity.getId());
		dto.setLocation(entity.getLocation());
		dto.setCapacity(entity.getCapacity());
		dto.setOccupiedSpaces(entity.getOccupiedSpaces());
		return dto;
	}

	public ParkingEntity toEntity(ParkingDto dto) {
		if (dto == null)
			return null;

		ParkingEntity entity = new ParkingEntity();
		entity.setId(dto.getId());
		entity.setLocation(dto.getLocation());
		entity.setCapacity(dto.getCapacity());
		entity.setOccupiedSpaces(dto.getOccupiedSpaces());
		return entity;
	}

	public List<ParkingDto> toDTOList(List<ParkingEntity> entity) {
		if (entity == null)
			return null;

		List<ParkingDto> dtoList = new ArrayList<>();

		for (ParkingEntity rd : entity) {
			ParkingDto dto = new ParkingDto();

			dto.setId(rd.getId());
			dto.setLocation(rd.getLocation());
			dto.setCapacity(rd.getCapacity());
			dto.setOccupiedSpaces(rd.getOccupiedSpaces());
			dtoList.add(dto);
		}
		return dtoList;
	}

}