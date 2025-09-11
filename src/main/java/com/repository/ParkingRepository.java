package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.repository.entity.ParkingEntity;

@Repository
public interface ParkingRepository extends JpaRepository<ParkingEntity, String> {

}
