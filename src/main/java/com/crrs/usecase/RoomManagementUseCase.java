package com.crrs.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crrs.constant.ErrorMessages;
import com.crrs.exception.RoomHasActiveReservationsException;
import com.crrs.exception.RoomNotFoundException;
import com.crrs.model.Room;
import com.crrs.service.ReservationService;
import com.crrs.service.RoomService;

@Service
public class RoomManagementUseCase {

    @Autowired
    private RoomService roomService;

    @Autowired
    private ReservationService reservationService;

    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    public Room getRoomById(UUID id) {
        Room room = roomService.getRoomById(id);
        if (room == null) {
            throw new RoomNotFoundException(ErrorMessages.ROOM_NOT_FOUND.format(id));
        }
        return room;
    }

    public void createRoom(Room room) {
        roomService.addRoom(room);
    }

    public void updateRoom(UUID id, Room room) {
        roomService.updateRoom(id, room);
    }

    public void deleteRoom(UUID id) {
        Room room = roomService.getRoomById(id);
        if (room == null) {
            throw new RoomNotFoundException(ErrorMessages.ROOM_NOT_FOUND.format(id));
        }

        if (reservationService.hasReservationsForRoom(id)) {
            throw new RoomHasActiveReservationsException(
                    ErrorMessages.ROOM_HAS_ACTIVE_RESERVATIONS.format(id));
        }

        roomService.deleteRoom(id);
    }
}
