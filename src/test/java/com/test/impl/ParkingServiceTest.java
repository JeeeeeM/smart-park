package com.test.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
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

import com.dto.ParkingDto;
import com.exception.ResourceNotFoundException;
import com.exception.ValidationException;
import com.repository.ParkingRepository;
import com.repository.VehicleRepository;
import com.repository.entity.ParkingEntity;
import com.repository.entity.VehicleEntity;
import com.service.impl.ParkingImpl;

public class ParkingServiceTest {
	@Mock
    private ParkingRepository parkingRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private ParkingImpl parkingService;

    private ParkingEntity parkingLot;
    private VehicleEntity vehicle;
    private final String lotId = "Park001";
    private final String vehiclePlateNum = "ABC-123";

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        parkingLot = new ParkingEntity();
        parkingLot.setId(lotId);
        parkingLot.setCapacity(2);
        parkingLot.setOccupiedSpaces(0);

        vehicle = new VehicleEntity();
        vehicle.setLicensePlate(vehiclePlateNum);
    }

    @Test
    void testRegisterParking() {
        ParkingDto dto = new ParkingDto();
        dto.setId(lotId);
        dto.setCapacity(10);

        when(parkingRepository.save(any(ParkingEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        parkingService.registerParking(dto);

        verify(parkingRepository, times(1)).save(any(ParkingEntity.class));
    }

    @Test
    void testCheckInVehicle_Success() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));
        when(vehicleRepository.findById(vehiclePlateNum)).thenReturn(Optional.of(vehicle));

        parkingService.checkInVehicle(lotId, vehiclePlateNum);

        assertEquals(1, parkingLot.getOccupiedSpaces());
        verify(parkingRepository).save(parkingLot);
    }

    @Test
    void testCheckInVehicle_LotNotFound() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> parkingService.checkInVehicle(lotId, vehiclePlateNum));
    }

    @Test
    void testCheckInVehicle_VehicleNotFound() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));
        when(vehicleRepository.findById(vehiclePlateNum)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> parkingService.checkInVehicle(lotId, vehiclePlateNum));
    }

    @Test
    void testCheckInVehicle_LotFull() {
        parkingLot.setOccupiedSpaces(2);
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));

        assertThrows(ValidationException.class,
                () -> parkingService.checkInVehicle(lotId, vehiclePlateNum));
    }

    @Test
    void testCheckOutVehicle_Success() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));
        when(vehicleRepository.findById(vehiclePlateNum)).thenReturn(Optional.of(vehicle));

    
        parkingService.checkInVehicle(lotId, vehiclePlateNum);
        assertEquals(1, parkingLot.getOccupiedSpaces());

  
        parkingService.checkOutVehicle(lotId, vehiclePlateNum);
        assertEquals(0, parkingLot.getOccupiedSpaces());
        verify(parkingRepository, times(2)).save(parkingLot);
    }

    @Test
    void testCheckOutVehicle_NotParked() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));

        assertThrows(ValidationException.class,
                () -> parkingService.checkOutVehicle(lotId, vehiclePlateNum));
    }

    @Test
    void testGetParkingLot_Success() {
        parkingLot.setOccupiedSpaces(1);
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));

        String response = parkingService.getParkingLot(lotId);

        assertTrue(response.contains("1 occupied"));
        assertTrue(response.contains("1 available"));
    }

    @Test
    void testGetParkingLot_NotFound() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> parkingService.getParkingLot(lotId));
    }

    @Test
    void testGetVehiclesInLot_Success() {
        when(parkingRepository.findById(lotId)).thenReturn(Optional.of(parkingLot));
        when(vehicleRepository.findById(vehiclePlateNum)).thenReturn(Optional.of(vehicle));
        when(vehicleRepository.findAllById(anySet())).thenReturn(Collections.singletonList(vehicle));

        parkingService.checkInVehicle(lotId, vehiclePlateNum);

        List<VehicleEntity> vehicles = parkingService.getVehiclesInLot(lotId);

        assertEquals(1, vehicles.size());
        assertEquals(vehiclePlateNum, vehicles.get(0).getLicensePlate());
    }

    @Test
    void testGetVehiclesInLot_Empty() {
        assertThrows(ResourceNotFoundException.class,
                () -> parkingService.getVehiclesInLot(lotId));
    }
}

