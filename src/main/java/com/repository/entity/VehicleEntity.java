package com.repository.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;


@Entity
public class VehicleEntity {
	
	@Id
	@NotBlank
	@Pattern(regexp = "^[A-Za-z0-9-]+$")
	private String licensePlate;

	@NotBlank
	@Pattern(regexp = "Car|Motorcycle|Truck")
	private String type;

	@NotBlank
	@Pattern(regexp = "^[A-Za-z ]+$")
	private String ownerName;

	public String getLicensePlate() {
		return licensePlate;
	}

	public void setLicensePlate(String licensePlate) {
		this.licensePlate = licensePlate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	
	
}
