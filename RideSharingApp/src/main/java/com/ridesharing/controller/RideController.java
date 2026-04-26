package com.ridesharing.controller;

import com.ridesharing.dto.RideRequestDTO;
import com.ridesharing.dto.RideResponseDTO;
import com.ridesharing.domain.Ride;
import com.ridesharing.service.RideService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for Ride operations.
 */
@RestController
@RequestMapping("/v1/rides")
@RequiredArgsConstructor
@Tag(name = "Rides", description = "Ride management endpoints")
public class RideController {
    
    private final RideService rideService;
    private final RideMapper rideMapper;

    @PostMapping("/request")
    @Operation(summary = "Request a new ride")
    public ResponseEntity<RideResponseDTO> requestRide(@Valid @RequestBody RideRequestDTO request) {
        Ride ride = rideService.requestRideFromDTO(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(rideMapper.toDTO(ride));
    }

    @GetMapping("/{rideId}")
    @Operation(summary = "Get ride details")
    public ResponseEntity<RideResponseDTO> getRide(@PathVariable String rideId) {
        Ride ride = rideService.getRideById(rideId);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @PostMapping("/{rideId}/accept")
    @Operation(summary = "Accept a ride")
    public ResponseEntity<RideResponseDTO> acceptRide(
            @PathVariable String rideId,
            @RequestParam String driverId) {
        Ride ride = rideService.acceptRideByDriver(rideId, driverId);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @PostMapping("/{rideId}/driver-arrived")
    @Operation(summary = "Mark driver as arrived at pickup")
    public ResponseEntity<RideResponseDTO> driverArrived(@PathVariable String rideId) {
        Ride ride = rideService.markDriverArrived(rideId);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @PostMapping("/{rideId}/start")
    @Operation(summary = "Start the ride")
    public ResponseEntity<RideResponseDTO> startRide(@PathVariable String rideId) {
        Ride ride = rideService.startRide(rideId);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @PostMapping("/{rideId}/complete")
    @Operation(summary = "Complete the ride")
    public ResponseEntity<RideResponseDTO> completeRide(@PathVariable String rideId) {
        Ride ride = rideService.completeRide(rideId);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @PostMapping("/{rideId}/cancel")
    @Operation(summary = "Cancel the ride")
    public ResponseEntity<RideResponseDTO> cancelRide(
            @PathVariable String rideId,
            @RequestParam String reason) {
        Ride ride = rideService.cancelRide(rideId, reason);
        return ResponseEntity.ok(rideMapper.toDTO(ride));
    }

    @GetMapping("/rider/{riderId}")
    @Operation(summary = "Get all rides for a rider")
    public ResponseEntity<List<RideResponseDTO>> getRidesForRider(@PathVariable String riderId) {
        List<Ride> rides = rideService.getRidesForRider(riderId);
        return ResponseEntity.ok(rides.stream().map(rideMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/driver/{driverId}")
    @Operation(summary = "Get all rides for a driver")
    public ResponseEntity<List<RideResponseDTO>> getRidesForDriver(@PathVariable String driverId) {
        List<Ride> rides = rideService.getRidesForDriver(driverId);
        return ResponseEntity.ok(rides.stream().map(rideMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/nearby")
    @Operation(summary = "Find nearby rides")
    public ResponseEntity<List<RideResponseDTO>> getNearbyRides(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "10") Integer radiusInKm) {
        List<Ride> rides = rideService.findNearbyRides(latitude, longitude, radiusInKm);
        return ResponseEntity.ok(rides.stream().map(rideMapper::toDTO).collect(Collectors.toList()));
    }

    @GetMapping("/ongoing")
    @Operation(summary = "Get all ongoing rides")
    public ResponseEntity<List<RideResponseDTO>> getOngoingRides() {
        List<Ride> rides = rideService.getOngoingRides();
        return ResponseEntity.ok(rides.stream().map(rideMapper::toDTO).collect(Collectors.toList()));
    }
}
