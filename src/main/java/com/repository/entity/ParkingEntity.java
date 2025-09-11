package com.repository.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
public class ParkingEntity {
	
    @Id
    @NotBlank
    @Size(max = 20)
    private String id;

    @NotBlank
    private String location;

    @Min(1)
    private int capacity;

    @Min(0)
    private int occupiedSpaces;
    
    @OneToMany(mappedBy = "parkingLot", cascade = CascadeType.ALL)
    private List<VehicleEntity> vehicles = new ArrayList<>();
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	public int getOccupiedSpaces() {
		return occupiedSpaces;
	}
	public void setOccupiedSpaces(int occupiedSpaces) {
		this.occupiedSpaces = occupiedSpaces;
	}
	public List<VehicleEntity> getVehicles() {
		return vehicles;
	}
	public void setVehicles(List<VehicleEntity> vehicles) {
		this.vehicles = vehicles;
	} 
	
	
	
}
