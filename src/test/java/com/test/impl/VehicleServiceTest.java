package com.test.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anySet;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dto.VehicleDto;
import com.exception.ResourceNotFoundException;
import com.repository.ParkingRepository;
import com.repository.VehicleRepository;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.impl.VehicleImpl;

public class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleImpl vehicleService;

    private VehicleEntity entity;
    private VehicleDto dto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        entity = new VehicleEntity();
        entity.setLicensePlate("ABC-123");
        entity.setType("TRUCK");
        entity.setOwnerName("JM");

        dto = new VehicleDto();
        dto.setLicensePlate("ABC-123");
        dto.setType("TRUCK");
        dto.setOwnerName("JM");
    }

    @Test
    void testRegisterVehicle_success() {
        when(vehicleRepository.save(any(VehicleEntity.class))).thenReturn(entity);

        VehicleEntity result = vehicleService.registerVehicle(entity);

        assertNotNull(result);
        assertEquals("ABC-123", result.getLicensePlate());
        verify(vehicleRepository, times(1)).save(entity);
    }

    @Test
    void testRetrieveAllVehicle_success() {
        when(vehicleRepository.findAll()).thenReturn(List.of(entity));

        List<VehicleDto> result = vehicleService.retrieveAllVehicle();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ABC-123", result.get(0).getLicensePlate());
        verify(vehicleRepository, times(1)).findAll();
    }

    @Test
    void testRetrieveAllVehicle_emptyList_throwsException() {
        when(vehicleRepository.findAll()).thenReturn(Collections.emptyList());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.retrieveAllVehicle());

        assertEquals("No Registered vehicle", exception.getMessage());
        verify(vehicleRepository, times(1)).findAll();
    }

    @Test
    void testGetVehiclesInLot_success() {
        String lotId = "Park001";
        when(vehicleRepository.findByParkingLotId(lotId)).thenReturn(List.of(entity));

        List<VehicleEntity> result = vehicleService.getVehiclesInLot(lotId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ABC-123", result.get(0).getLicensePlate());
        verify(vehicleRepository, times(1)).findByParkingLotId(lotId);
    }

    @Test
    void testGetVehiclesInLot_emptyList_throwsException() {
        String lotId = "PARK001";
        when(vehicleRepository.findByParkingLotId(lotId)).thenReturn(Collections.emptyList());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.getVehiclesInLot(lotId));

        assertEquals("No Vehicle Parked in Lot " + lotId, exception.getMessage());
        verify(vehicleRepository, times(1)).findByParkingLotId(lotId);
    }
}
