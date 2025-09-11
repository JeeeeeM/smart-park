package com.test.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dto.VehicleDto;
import com.exception.ResourceNotFoundException;
import com.repository.VehicleRepository;
import com.repository.entity.VehicleEntity;
import com.service.impl.VehicleImpl;

public class VehicleServiceTest {
    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleImpl vehicleService;

    private VehicleEntity entity;
    private VehicleDto dto;

    private final String plate = "ABC-123";

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        entity = new VehicleEntity();
        entity.setLicensePlate(plate);
        entity.setOwnerName("Porras");
        entity.setType("Motorcycle");

        dto = new VehicleDto();
        dto.setLicensePlate(plate);
        dto.setOwnerName("JM");
        dto.setType("Truck");
    }

    @Test
    void testRegisterVehicle_Success() {
        when(vehicleRepository.save(any(VehicleEntity.class))).thenReturn(entity);

        VehicleEntity saved = vehicleService.registerVehicle(entity);

        assertNotNull(saved);
        assertEquals(plate, saved.getLicensePlate());
        verify(vehicleRepository, times(1)).save(entity);
    }

    @Test
    void testRetrieveAllVehicle_Success() {
        when(vehicleRepository.findAll()).thenReturn(List.of(entity));

        List<VehicleDto> dtos = vehicleService.retrieveAllVehicle();

        assertEquals(1, dtos.size());
        assertEquals(plate, dtos.get(0).getLicensePlate());
        verify(vehicleRepository, times(1)).findAll();
    }

    @Test
    void testRetrieveAllVehicle_EmptyListThrowsException() {
        when(vehicleRepository.findAll()).thenReturn(Collections.emptyList());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.retrieveAllVehicle());

        assertEquals("No Registered vehicle", exception.getMessage());
        verify(vehicleRepository, times(1)).findAll();
    }
}
