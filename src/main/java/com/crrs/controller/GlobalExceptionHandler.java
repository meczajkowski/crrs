package com.crrs.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.crrs.exception.RoomAlreadyExistsException;
import com.crrs.exception.RoomHasActiveReservationsException;
import com.crrs.exception.RoomNotFoundException;
import com.crrs.exception.ReservationAlreadyExistsException;
import com.crrs.exception.ReservationNotFoundException;

/**
 * GlobalExceptionHandler - centralna obsługa błędów dla całej aplikacji
 * 
 * Zamiast obsługiwać błędy w każdym kontrolerze osobno,
 * obsługujemy je tutaj w jednym miejscu.
 * 
 * @RestControllerAdvice = "zastosuj to do wszystkich @RestController"
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Obsługa: Sala nie znaleziona (404)
     * 
     * Gdy Service rzuci RoomNotFoundException,
     * ta metoda ją złapie i zwróci HTTP 404
     */
    @ExceptionHandler(RoomNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleRoomNotFound(RoomNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Obsługa: Sala już istnieje (409 Conflict)
     * 
     * Gdy Service rzuci RoomAlreadyExistsException,
     * ta metoda ją złapie i zwróci HTTP 409
     */
    @ExceptionHandler(RoomAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleRoomAlreadyExists(RoomAlreadyExistsException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    /**
     * Obsługa: Sala ma aktywne rezerwacje (409 Conflict)
     * 
     * Gdy Service rzuci RoomHasActiveReservationsException,
     * ta metoda ją złapie i zwróci HTTP 409
     */
    @ExceptionHandler(RoomHasActiveReservationsException.class)
    public ResponseEntity<ErrorResponse> handleRoomHasActiveReservations(RoomHasActiveReservationsException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    /**
     * Obsługa: Rezerwacja nie znaleziona (404)
     */
    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleReservationNotFound(ReservationNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Obsługa: Rezerwacja już istnieje (409 Conflict)
     */
    @ExceptionHandler(ReservationAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleReservationAlreadyExists(ReservationAlreadyExistsException ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    /**
     * Obsługa: Wszystkie inne błędy (500)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Wewnętrzny błąd serwera: " + ex.getMessage(),
                System.currentTimeMillis());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    public static class ErrorResponse {
        private int status;
        private String message;
        private long timestamp;

        public ErrorResponse(int status, String message, long timestamp) {
            this.status = status;
            this.message = message;
            this.timestamp = timestamp;
        }

        public int getStatus() {
            return status;
        }

        public String getMessage() {
            return message;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }
}
