package com.repository;

import java.util.Optional;


import com.repository.entity.VehicleEntity;

public interface VehicleRepository {

	Optional<VehicleEntity> findById(String licensePlate);

}
