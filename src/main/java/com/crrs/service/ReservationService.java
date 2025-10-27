package com.crrs.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crrs.constant.ErrorMessages;
import com.crrs.exception.ReservationAlreadyExistsException;
import com.crrs.exception.ReservationNotFoundException;
import com.crrs.model.Reservation;
import com.crrs.repository.JpaReservationRepository;

@Service
public class ReservationService {
    @Autowired
    private JpaReservationRepository repository;

    public Reservation getReservationById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    public void addReservation(Reservation reservation) {
        if (reservation.getId() != null && getReservationById(reservation.getId()) != null) {
            throw new ReservationAlreadyExistsException(
                    ErrorMessages.RESERVATION_ALREADY_EXISTS.format(reservation.getId()));
        }

        repository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    public void updateReservation(UUID id, Reservation reservation) {
        Reservation existingReservation = getReservationById(id);
        if (existingReservation == null) {
            throw new ReservationNotFoundException(ErrorMessages.RESERVATION_NOT_FOUND.format(id));
        }
        existingReservation.setRoomId(reservation.getRoomId());
        existingReservation.setUserEmail(reservation.getUserEmail());
        existingReservation.setStartDate(reservation.getStartDate());
        existingReservation.setEndDate(reservation.getEndDate());
        existingReservation.setStatus(reservation.getStatus());

        repository.save(existingReservation);
    }

    public void deleteReservation(UUID id) {
        Reservation existingReservation = getReservationById(id);
        if (existingReservation == null) {
            throw new ReservationNotFoundException(ErrorMessages.RESERVATION_NOT_FOUND.format(id));
        }
        repository.deleteById(id);
    }

    public boolean hasReservationsForRoom(UUID roomId) {
        List<Reservation> reservations = repository.findAll();
        return reservations.stream()
                .anyMatch(reservation -> reservation.getRoomId().equals(roomId));
    }
}