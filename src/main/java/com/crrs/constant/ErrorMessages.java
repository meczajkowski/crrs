package com.crrs.constant;

public enum ErrorMessages {
    ROOM_NOT_FOUND("Room with id %s does not exist"),
    ROOM_ALREADY_EXISTS("Room with id %s already exists"),
    ROOM_HAS_ACTIVE_RESERVATIONS(
            "Cannot delete room with id %s. Active or future reservations exist. Delete them first."),

    RESERVATION_NOT_FOUND("Reservation with id %s does not exist"),
    RESERVATION_ALREADY_EXISTS("Reservation with id %s already exists"),

    INVALID_ROOM_ID("Invalid room ID: %s");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}
