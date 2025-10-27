package com.crrs.mapper;

import com.crrs.dto.ReservationDTO;
import com.crrs.model.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public ReservationDTO toDTO(Reservation reservation) {
        if (reservation == null) {
            return null;
        }
        return new ReservationDTO(
                reservation.getId(),
                reservation.getRoomId(),
                reservation.getUserEmail(),
                reservation.getStartDate(),
                reservation.getEndDate(),
                reservation.getStatus());
    }

    public Reservation toEntity(ReservationDTO dto) {
        if (dto == null) {
            return null;
        }

        Reservation reservation = new Reservation();
        reservation.setRoomId(dto.getRoomId());
        reservation.setUserEmail(dto.getUserEmail());
        reservation.setStartDate(dto.getStartDate());
        reservation.setEndDate(dto.getEndDate());
        reservation.setStatus(dto.getStatus());
        return reservation;
    }
}
