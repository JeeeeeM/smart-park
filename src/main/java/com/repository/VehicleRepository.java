package com.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.repository.entity.VehicleEntity;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity, String> {

	Optional<VehicleEntity> findById(String licensePlate);

	List<VehicleEntity> findByParkingLotId(String lotId);

}
