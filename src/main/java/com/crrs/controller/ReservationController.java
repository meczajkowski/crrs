package com.crrs.controller;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import com.crrs.dto.ReservationDTO;
import com.crrs.mapper.ReservationMapper;
import com.crrs.model.Reservation;
import com.crrs.usecase.ReservationManagementUseCase;

@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservations", description = "API for managing room reservations")
public class ReservationController {

    @Autowired
    private ReservationManagementUseCase reservationManagementUseCase;

    @Autowired
    private ReservationMapper reservationMapper;

    @GetMapping
    @Operation(summary = "Get all reservations", description = "Returns a list of all room reservations")
    @ApiResponse(responseCode = "200", description = "Reservations retrieved successfully")
    public ResponseEntity<List<ReservationDTO>> getAllReservations() {
        List<ReservationDTO> reservations = reservationManagementUseCase.getAllReservations()
                .stream()
                .map(reservationMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get reservation by ID", description = "Returns details of a specific reservation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reservation found"),
            @ApiResponse(responseCode = "404", description = "Reservation not found")
    })
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable("id") UUID id) {
        Reservation reservation = reservationManagementUseCase.getReservationById(id);
        ReservationDTO reservationDTO = reservationMapper.toDTO(reservation);

        return ResponseEntity.ok(reservationDTO);
    }

    @PostMapping
    @Operation(summary = "Create new reservation", description = "Creates a new room reservation in the database")
    @ApiResponse(responseCode = "201", description = "Reservation created successfully")
    public ResponseEntity<ReservationDTO> createReservation(@RequestBody ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        reservationManagementUseCase.createReservation(reservation);
        Reservation savedReservation = reservationManagementUseCase.getReservationById(reservation.getId());
        ReservationDTO savedReservationDTO = reservationMapper.toDTO(savedReservation);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedReservationDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update reservation", description = "Updates an existing reservation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reservation updated successfully"),
            @ApiResponse(responseCode = "404", description = "Reservation not found")
    })
    public ResponseEntity<ReservationDTO> updateReservation(
            @PathVariable("id") UUID id,
            @RequestBody ReservationDTO reservationDTO) {

        Reservation reservation = reservationMapper.toEntity(reservationDTO);
        reservationManagementUseCase.updateReservation(id, reservation);
        Reservation updatedReservation = reservationManagementUseCase.getReservationById(id);
        ReservationDTO updatedReservationDTO = reservationMapper.toDTO(updatedReservation);

        return ResponseEntity.ok(updatedReservationDTO);
    }

 
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete reservation", description = "Deletes a reservation from the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Reservation deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Reservation not found")
    })
    public ResponseEntity<Void> deleteReservation(@PathVariable("id") UUID id) {
        reservationManagementUseCase.deleteReservation(id);

        return ResponseEntity.noContent().build();
    }
}
