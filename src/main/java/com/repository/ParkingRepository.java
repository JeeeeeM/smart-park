package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.repository.entity.ParkingEntity;

public interface ParkingRepository extends JpaRepository<ParkingEntity, String> {

}
