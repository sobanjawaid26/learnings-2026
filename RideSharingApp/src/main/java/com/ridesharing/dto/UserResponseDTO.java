package com.ridesharing.dto;

import com.ridesharing.model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO for user response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {
    
    private String userId;
    private String name;
    private String email;
    private String phoneNumber;
    private Double rating;
    private UserRole role;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
