package com.ridesharing.controller;

import com.ridesharing.dto.UserRegistrationDTO;
import com.ridesharing.dto.UserResponseDTO;
import com.ridesharing.domain.User;
import com.ridesharing.service.UserService;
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
 * REST Controller for User operations.
 */
@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User management endpoints")
public class UserController {
    
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody UserRegistrationDTO request) {
        User user = userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toDTO(user));
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Get user details")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable String userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(userMapper.toDTO(user));
    }

    @PutMapping("/{userId}")
    @Operation(summary = "Update user profile")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable String userId,
            @Valid @RequestBody UserRegistrationDTO request) {
        User user = userService.updateUser(userId, request);
        return ResponseEntity.ok(userMapper.toDTO(user));
    }

    @PostMapping("/{userId}/deactivate")
    @Operation(summary = "Deactivate user account")
    public ResponseEntity<Void> deactivateUser(@PathVariable String userId) {
        userService.deactivateUser(userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{userId}/activate")
    @Operation(summary = "Activate user account")
    public ResponseEntity<Void> activateUser(@PathVariable String userId) {
        userService.activateUser(userId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}/rating")
    @Operation(summary = "Update user rating")
    public ResponseEntity<Void> updateRating(
            @PathVariable String userId,
            @RequestParam Double rating) {
        userService.updateUserRating(userId, rating);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get user by email")
    public ResponseEntity<UserResponseDTO> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(userMapper.toDTO(user));
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Get users by role")
    public ResponseEntity<List<UserResponseDTO>> getUsersByRole(@PathVariable String role) {
        List<User> users = userService.getUsersByRole(role);
        return ResponseEntity.ok(users.stream().map(userMapper::toDTO).collect(Collectors.toList()));
    }
}
