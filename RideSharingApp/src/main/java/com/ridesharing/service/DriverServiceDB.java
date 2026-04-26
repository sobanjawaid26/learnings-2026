package com.ridesharing.service;

import com.ridesharing.domain.Driver;
import com.ridesharing.model.Location;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Spring Boot version of DriverService with database persistence and Redis caching.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DriverServiceDB {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Driver goes online.
     */
    @CacheEvict(value = "drivers", key = "#driverId")
    public Driver goOnline(String driverId, Double latitude, Double longitude) {
        Driver driver = (Driver) userRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        if (driver.getVehicle() == null) {
            throw new IllegalStateException("Vehicle information required to go online");
        }

        Location location = new Location(latitude, longitude);
        driver.updateLocation(location);
        driver.goOnline();

        Driver savedDriver = userRepository.save(driver);

        // Cache driver location in Redis for quick access (5 minutes TTL)
        String locationKey = "driver:location:" + driverId;
        redisTemplate.opsForValue().set(locationKey, location, 5, TimeUnit.MINUTES);

        log.info("Driver {} going online at {}", driverId, location);
        return savedDriver;
    }

    /**
     * Driver goes offline.
     */
    @CacheEvict(value = "drivers", key = "#driverId")
    public Driver goOffline(String driverId) {
        Driver driver = (Driver) userRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        driver.goOffline();
        Driver savedDriver = userRepository.save(driver);

        // Remove from Redis cache
        redisTemplate.delete("driver:location:" + driverId);

        log.info("Driver {} going offline", driverId);
        return savedDriver;
    }

    /**
     * Update driver location.
     */
    public void updateLocation(String driverId, Double latitude, Double longitude) {
        Driver driver = (Driver) userRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        if (!driver.isAvailable()) {
            throw new IllegalStateException("Driver is offline");
        }

        Location location = new Location(latitude, longitude);
        driver.updateLocation(location);
        userRepository.save(driver);

        // Update Redis cache
        String locationKey = "driver:location:" + driverId;
        redisTemplate.opsForValue().set(locationKey, location, 5, TimeUnit.MINUTES);

        log.info("Driver {} location updated to {}", driverId, location);
    }

    /**
     * Get all available drivers (with Redis caching).
     */
    @Cacheable(value = "availableDrivers", unless = "#result.isEmpty()")
    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByIsAvailableTrue();
    }

    /**
     * Get nearby available drivers.
     */
    public List<Driver> getNearbyAvailableDrivers(Double latitude, Double longitude, Integer radiusInKm) {
        Integer radiusInMeters = radiusInKm * 1000;
        return driverRepository.findNearbyAvailableDrivers(latitude, longitude, radiusInMeters);
    }

    /**
     * Get top-rated drivers.
     */
    @Cacheable(value = "topRatedDrivers", key = "#minRating")
    public List<Driver> getTopRatedDrivers(Double minRating) {
        return driverRepository.findByRatingGreaterThanEqual(minRating);
    }

    /**
     * Get driver statistics.
     */
    public String getDriverStats(String driverId) {
        Driver driver = (Driver) userRepository.findById(driverId)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));

        return String.format(
                "Driver: %s\nRating: %.2f\nTotal Rides: %d\nTotal Earnings: $%.2f\nAvg Earnings/Ride: $%.2f",
                driver.getName(),
                driver.getRating(),
                driver.getTotalRidesCompleted(),
                driver.getTotalEarnings(),
                driver.getAverageEarningsPerRide()
        );
    }
}
