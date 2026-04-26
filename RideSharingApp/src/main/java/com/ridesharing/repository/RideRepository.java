package com.ridesharing.repository;

import com.ridesharing.domain.Ride;
import com.ridesharing.model.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository for Ride entity.
 */
@Repository
public interface RideRepository extends JpaRepository<Ride, String> {
    
    List<Ride> findByRiderId(String riderId);
    
    List<Ride> findByDriverId(String driverId);
    
    List<Ride> findByStatus(RideStatus status);
    
    @Query("SELECT r FROM Ride r WHERE r.status IN ('REQUESTED', 'ACCEPTED', 'ARRIVED', 'IN_PROGRESS')")
    List<Ride> findOngoingRides();
    
    List<Ride> findByRequestedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query(value = "SELECT * FROM rides WHERE " +
            "earth_distance(ll_to_earth(pickup_latitude, pickup_longitude), " +
            "ll_to_earth(:latitude, :longitude)) < :radiusInMeters",
            nativeQuery = true)
    List<Ride> findNearbyRides(@Param("latitude") Double latitude, 
                               @Param("longitude") Double longitude,
                               @Param("radiusInMeters") Integer radiusInMeters);
}
