package com.crrs.constant;

public enum ApiPaths {
    ROOMS("/api/rooms", "Rooms API"),
    ROOMS_BY_ID("/api/rooms/{id}", "Room by ID"),
    RESERVATIONS("/api/reservations", "Reservations API"),
    RESERVATIONS_BY_ID("/api/reservations/{id}", "Reservation by ID");

    private final String path;
    private final String description;

    ApiPaths(String path, String description) {
        this.path = path;
        this.description = description;
    }

    public String getPath() {
        return path;
    }

    public String getDescription() {
        return description;
    }
}
