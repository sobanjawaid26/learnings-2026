package com.ridesharing.model;

/**
 * Enum representing different roles a user can have in the system.
 * Interview Tip: Shows role-based design.
 */
public enum UserRole {
    RIDER("Passenger who requests rides"),
    DRIVER("Driver who provides rides"),
    ADMIN("Administrator with system access");

    private final String description;

    UserRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
