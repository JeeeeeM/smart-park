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
	    public ParkingDto registerParkingLot(@RequestBody ParkingDto dto);
	    
	    @PostMapping("/vehicles")
	    VehicleDto registerVehicle(@Valid @RequestBody VehicleDto dto);

	    @PostMapping("/parking-lots/{lotId}/check-in/{licensePlate}")
	    String checkIn(@PathVariable String lotId, @PathVariable String licensePlate);

	    @PostMapping("/parking-lots/{lotId}/check-out/{licensePlate}")
	    String checkOut(@PathVariable String lotId, @PathVariable String licensePlate);

	    @GetMapping("/parking-lots/{lotId}/occupancy")
	    String getOccupancy(@PathVariable String lotId);

	    @GetMapping("/parking-lots/{lotId}/vehicles")
	    List<VehicleDto> getVehicles(@PathVariable String lotId);
	    
}
