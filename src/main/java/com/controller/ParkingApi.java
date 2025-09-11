package com.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dto.ParkingDto;
import com.dto.VehicleDto;

@RequestMapping("api/parking")
public interface ParkingApi {


	    @PostMapping
	    public String registerParkingLot(@RequestBody ParkingDto dto);
	    
	    @PostMapping("/vehicles")
	    VehicleDto registerVehicle(@Valid @RequestBody VehicleDto dto);

	    @PostMapping("/check-in/{lotId}/{licensePlate}")
	    String checkIn(@PathVariable String lotId, @PathVariable String licensePlate);

	    @PostMapping("/check-out/{lotId}/{licensePlate}")
	    String checkOut(@PathVariable String lotId, @PathVariable String licensePlate);

	    @GetMapping("/occupancy/{lotId}")
	    String getOccupancy(@PathVariable String lotId);

	    @GetMapping("/vehicles/{lotId}")
	    List<VehicleDto> getVehicles(@PathVariable String lotId);
	    
}
