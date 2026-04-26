package com.ridesharing.service;

import com.ridesharing.config.KafkaConfig;
import com.ridesharing.domain.Driver;
import com.ridesharing.domain.Ride;
import com.ridesharing.domain.Rider;
import com.ridesharing.dto.RideRequestDTO;
import com.ridesharing.event.RideCompletedEvent;
import com.ridesharing.event.RideRequestedEvent;
import com.ridesharing.exception.RideNotFoundException;
import com.ridesharing.model.Location;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RideRepository;
import com.ridesharing.repository.UserRepository;
import com.ridesharing.util.IDGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Spring Boot version of RideService with database persistence and Kafka events.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RideServiceDB {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final RideEventPublisher eventPublisher;
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Request a ride from DTO.
     */
    public Ride requestRideFromDTO(RideRequestDTO dto) {
        Rider rider = (Rider) userRepository.findById(dto.getRiderId())
                .orElseThrow(() -> new IllegalArgumentException("Rider not found"));

        if (!rider.isActive()) {
            throw new IllegalArgumentException("Rider account is inactive");
        }

        Location pickup = new Location(dto.getPickupLatitude(), dto.getPickupLongitude());
        Location dropoff = new Location(dto.getDropoffLatitude(), dto.getDropoffLongitude());

        String rideId = IDGenerator.generateRideID();
        Ride ride = new Ride(rideId, rider, pickup, dropoff);
        ride.setPaymentMethod(dto.getPaymentMethod());

        Ride savedRide = rideRepository.save(ride);

        // Publish event
        RideRequestedEvent event = RideRequestedEvent.builder()
                .rideId(rideId)
                .riderId(rider.getUserId())
                .pickupLatitude(pickup.getLatitude())
                .pickupLongitude(pickup.getLongitude())
                .dropoffLatitude(dropoff.getLatitude())
                .dropoffLongitude(dropoff.getLongitude())
                .estimatedFare(ride.getEstimatedFare())
                .requestedAt(ride.getRequestedAt())
                .build();
        eventPublisher.publishRideRequested(event);

        // Cache ride for quick access
        cacheRide(savedRide);

        log.info("Ride requested: {}", rideId);
        return savedRide;
    }

    /**
     * Get ride by ID with caching.
     */
    @Cacheable(value = "rides", key = "#rideId")
    public Ride getRideById(String rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new RideNotFoundException(rideId));
    }

    /**
     * Accept ride by driver.
     */
    @CacheEvict(value = "rides", key = "#rideId")
    public Ride acceptRideByDriver(String rideId, String driverId) {
        Ride ride = getRideById(rideId);
        Driver driver = (Driver) userRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        ride.acceptRide(driver);
        Ride savedRide = rideRepository.save(ride);

        eventPublisher.publishRideAccepted(rideId, driverId);
        cacheRide(savedRide);

        log.info("Ride accepted: {} by driver: {}", rideId, driverId);
        return savedRide;
    }

    /**
     * Mark driver as arrived.
     */
    @CacheEvict(value = "rides", key = "#rideId")
    public Ride markDriverArrived(String rideId) {
        Ride ride = getRideById(rideId);
        ride.markDriverArrived();
        Ride savedRide = rideRepository.save(ride);
        cacheRide(savedRide);
        log.info("Driver arrived for ride: {}", rideId);
        return savedRide;
    }

    /**
     * Start ride.
     */
    @CacheEvict(value = "rides", key = "#rideId")
    public Ride startRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.startRide();
        Ride savedRide = rideRepository.save(ride);
        cacheRide(savedRide);
        log.info("Ride started: {}", rideId);
        return savedRide;
    }

    /**
     * Complete ride.
     */
    @CacheEvict(value = "rides", key = "#rideId")
    public Ride completeRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.completeRide();

        Driver driver = ride.getDriver();
        Rider rider = ride.getRider();

        rider.addRideToHistory(rideId);
        driver.addCompletedRide(rideId);
        driver.addEarnings(ride.getActualFare());

        userRepository.save(driver);
        userRepository.save(rider);
        Ride savedRide = rideRepository.save(ride);

        // Publish event
        RideCompletedEvent event = RideCompletedEvent.builder()
                .rideId(rideId)
                .riderId(rider.getUserId())
                .driverId(driver.getUserId())
                .fare(ride.getActualFare())
                .distanceInKm(ride.getDistanceInKm())
                .completedAt(ride.getCompletedAt())
                .build();
        eventPublisher.publishRideCompleted(event);

        log.info("Ride completed: {} with fare: {}", rideId, ride.getActualFare());
        return savedRide;
    }

    /**
     * Cancel ride.
     */
    @CacheEvict(value = "rides", key = "#rideId")
    public Ride cancelRide(String rideId, String reason) {
        Ride ride = getRideById(rideId);
        ride.cancelRide(reason);
        Ride savedRide = rideRepository.save(ride);
        eventPublisher.publishRideCancelled(rideId, reason);
        log.info("Ride cancelled: {} with reason: {}", rideId, reason);
        return savedRide;
    }

    /**
     * Find nearby rides.
     */
    public List<Ride> findNearbyRides(Double latitude, Double longitude, Integer radiusInKm) {
        Integer radiusInMeters = radiusInKm * 1000;
        return rideRepository.findNearbyRides(latitude, longitude, radiusInMeters);
    }

    /**
     * Get rides for a rider.
     */
    public List<Ride> getRidesForRider(String riderId) {
        return rideRepository.findByRiderId(riderId);
    }

    /**
     * Get rides for a driver.
     */
    public List<Ride> getRidesForDriver(String driverId) {
        return rideRepository.findByDriverId(driverId);
    }

    /**
     * Get all ongoing rides.
     */
    public List<Ride> getOngoingRides() {
        return rideRepository.findOngoingRides();
    }

    /**
     * Cache ride in Redis for quick access (1 hour TTL).
     */
    private void cacheRide(Ride ride) {
        redisTemplate.opsForValue().set("ride:" + ride.getRideId(), ride, 1, TimeUnit.HOURS);
    }
}
