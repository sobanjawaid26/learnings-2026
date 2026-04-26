package com.ridesharing.service;

import com.ridesharing.domain.User;
import com.ridesharing.dto.UserRegistrationDTO;
import com.ridesharing.exception.UserNotFoundException;
import com.ridesharing.model.UserRole;
import com.ridesharing.repository.UserRepository;
import com.ridesharing.util.IDGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Spring Boot version of UserService with database persistence.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserService {
    
    private final UserRepository userRepository;

    /**
     * Register a new user from DTO.
     */
    public User registerUser(UserRegistrationDTO dto) {
        // Check if user already exists
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User with this email already exists");
        }

        String userId = IDGenerator.generateUserID();
        User user = new User(userId, dto.getName(), dto.getEmail(), dto.getPhoneNumber(), dto.getRole());
        User savedUser = userRepository.save(user);
        log.info("User registered: {} with role: {}", userId, dto.getRole());
        return savedUser;
    }

    /**
     * Get user by ID with caching.
     */
    @Cacheable(value = "users", key = "#userId")
    public User getUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    /**
     * Get user by email.
     */
    @Cacheable(value = "users", key = "#email")
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + email));
    }

    /**
     * Update user profile.
     */
    @CacheEvict(value = "users", key = "#userId")
    public User updateUser(String userId, UserRegistrationDTO dto) {
        User user = getUserById(userId);
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        User updated = userRepository.save(user);
        log.info("User updated: {}", userId);
        return updated;
    }

    /**
     * Deactivate user.
     */
    @CacheEvict(value = "users", key = "#userId")
    public void deactivateUser(String userId) {
        User user = getUserById(userId);
        user.deactivate();
        userRepository.save(user);
        log.info("User deactivated: {}", userId);
    }

    /**
     * Activate user.
     */
    @CacheEvict(value = "users", key = "#userId")
    public void activateUser(String userId) {
        User user = getUserById(userId);
        user.activate();
        userRepository.save(user);
        log.info("User activated: {}", userId);
    }

    /**
     * Update user rating.
     */
    @CacheEvict(value = "users", key = "#userId")
    public void updateUserRating(String userId, Double rating) {
        User user = getUserById(userId);
        user.updateRating(rating);
        userRepository.save(user);
        log.info("User rating updated: {} -> {}", userId, rating);
    }

    /**
     * Get all riders.
     */
    public List<User> getUsersByRole(String role) {
        UserRole userRole = UserRole.valueOf(role.toUpperCase());
        return userRepository.findByRole(userRole);
    }

    /**
     * Get all active users.
     */
    public List<User> getAllActiveUsers() {
        return userRepository.findByIsActiveTrue();
    }
}
