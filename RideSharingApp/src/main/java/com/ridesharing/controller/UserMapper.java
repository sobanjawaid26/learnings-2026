package com.ridesharing.controller;

import com.ridesharing.dto.UserResponseDTO;
import com.ridesharing.domain.User;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for User entity to DTO conversion.
 */
@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserResponseDTO toDTO(User user);
    
    User toEntity(UserResponseDTO dto);
}
