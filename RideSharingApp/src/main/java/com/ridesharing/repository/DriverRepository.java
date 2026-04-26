package com.ridesharing.repository;

import com.ridesharing.domain.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Driver entity.
 */
@Repository
public interface DriverRepository extends JpaRepository<Driver, String> {
    
    List<Driver> findByIsAvailableTrue();
    
    @Query(value = "SELECT * FROM drivers d WHERE d.is_available = true AND " +
            "earth_distance(ll_to_earth(d.current_latitude, d.current_longitude), " +
            "ll_to_earth(:latitude, :longitude)) < :radiusInMeters " +
            "ORDER BY earth_distance(ll_to_earth(d.current_latitude, d.current_longitude), " +
            "ll_to_earth(:latitude, :longitude))",
            nativeQuery = true)
    List<Driver> findNearbyAvailableDrivers(@Param("latitude") Double latitude,
                                           @Param("longitude") Double longitude,
                                           @Param("radiusInMeters") Integer radiusInMeters);
    
    List<Driver> findByRatingGreaterThanEqual(Double minRating);
}
