package com.ridesharing.controller;

import com.ridesharing.dto.UserResponseDTO;
import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Vehicle;
import com.ridesharing.service.DriverService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Driver operations.
 */
@RestController
@RequestMapping("/v1/drivers")
@RequiredArgsConstructor
@Tag(name = "Drivers", description = "Driver management endpoints")
public class DriverController {
    
    private final DriverService driverService;
    private final UserMapper userMapper;

    @PostMapping("/{driverId}/go-online")
    @Operation(summary = "Driver goes online")
    public ResponseEntity<UserResponseDTO> goOnline(
            @PathVariable String driverId,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {
        Driver driver = driverService.goOnline(driverId, latitude, longitude);
        return ResponseEntity.ok(userMapper.toDTO(driver));
    }

    @PostMapping("/{driverId}/go-offline")
    @Operation(summary = "Driver goes offline")
    public ResponseEntity<UserResponseDTO> goOffline(@PathVariable String driverId) {
        Driver driver = driverService.goOffline(driverId);
        return ResponseEntity.ok(userMapper.toDTO(driver));
    }

    @PutMapping("/{driverId}/location")
    @Operation(summary = "Update driver location")
    public ResponseEntity<Void> updateLocation(
            @PathVariable String driverId,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {
        driverService.updateLocation(driverId, latitude, longitude);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/available")
    @Operation(summary = "Get all available drivers")
    public ResponseEntity<List<UserResponseDTO>> getAvailableDrivers() {
        List<Driver> drivers = driverService.getAvailableDrivers();
        return ResponseEntity.ok(drivers.stream().map(userMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/nearby")
    @Operation(summary = "Get nearby drivers")
    public ResponseEntity<List<UserResponseDTO>> getNearbyDrivers(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "10") Integer radiusInKm) {
        List<Driver> drivers = driverService.getNearbyAvailableDrivers(latitude, longitude, radiusInKm);
        return ResponseEntity.ok(drivers.stream().map(userMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/top-rated")
    @Operation(summary = "Get top-rated drivers")
    public ResponseEntity<List<UserResponseDTO>> getTopRatedDrivers(
            @RequestParam(defaultValue = "4.5") Double minRating) {
        List<Driver> drivers = driverService.getTopRatedDrivers(minRating);
        return ResponseEntity.ok(drivers.stream().map(userMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/{driverId}/stats")
    @Operation(summary = "Get driver statistics")
    public ResponseEntity<String> getDriverStats(@PathVariable String driverId) {
        String stats = driverService.getDriverStats(driverId);
        return ResponseEntity.ok(stats);
    }
}
