package com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dto.VehicleDto;


@RequestMapping("/api/vehicle")
public interface VehicleApi {

	@GetMapping()
	public List<VehicleDto> retrieveAllRegistered();
}
