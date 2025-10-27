package com.crrs.exception;

public class RoomHasActiveReservationsException extends RuntimeException {
    public RoomHasActiveReservationsException(String message) {
        super(message);
    }

    public RoomHasActiveReservationsException(String message, Throwable cause) {
        super(message, cause);
    }
}
