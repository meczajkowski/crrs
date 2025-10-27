package com.crrs.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crrs.constant.ErrorMessages;
import com.crrs.exception.ReservationNotFoundException;
import com.crrs.exception.RoomNotFoundException;
import com.crrs.model.Reservation;
import com.crrs.service.ReservationService;
import com.crrs.service.RoomService;

@Service
public class ReservationManagementUseCase {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private RoomService roomService;

    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    public Reservation getReservationById(UUID id) {
        Reservation reservation = reservationService.getReservationById(id);
        if (reservation == null) {
            throw new ReservationNotFoundException(ErrorMessages.RESERVATION_NOT_FOUND.format(id));
        }
        return reservation;
    }

    public void createReservation(Reservation reservation) {
        if (roomService.getRoomById(reservation.getRoomId()) == null) {
            throw new RoomNotFoundException(ErrorMessages.INVALID_ROOM_ID.format(reservation.getRoomId()));
        }

        reservationService.addReservation(reservation);
    }

    public void updateReservation(UUID id, Reservation reservation) {
        Reservation existingReservation = reservationService.getReservationById(id);
        if (existingReservation == null) {
            throw new ReservationNotFoundException(ErrorMessages.RESERVATION_NOT_FOUND.format(id));
        }

        if (!existingReservation.getRoomId().equals(reservation.getRoomId())) {
            if (roomService.getRoomById(reservation.getRoomId()) == null) {
                throw new RoomNotFoundException(ErrorMessages.INVALID_ROOM_ID.format(reservation.getRoomId()));
            }
        }

        reservationService.updateReservation(id, reservation);
    }

    public void deleteReservation(UUID id) {
        reservationService.deleteReservation(id);
    }
}
