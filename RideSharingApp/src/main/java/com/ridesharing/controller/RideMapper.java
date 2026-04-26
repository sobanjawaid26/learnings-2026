package com.ridesharing.controller;

import com.ridesharing.dto.RideResponseDTO;
import com.ridesharing.domain.Ride;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for Ride entity to DTO conversion.
 */
@Mapper(componentModel = "spring")
public interface RideMapper {
    
    RideResponseDTO toDTO(Ride ride);
    
    Ride toEntity(RideResponseDTO dto);
}
