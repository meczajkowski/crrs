package com.crrs.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crrs.constant.ErrorMessages;
import com.crrs.exception.RoomAlreadyExistsException;
import com.crrs.exception.RoomNotFoundException;
import com.crrs.model.Room;
import com.crrs.repository.JpaRoomRepository;

@Service
public class RoomService {
    @Autowired
    private JpaRoomRepository repository;

    public Room getRoomById(UUID id) {
        return repository.findById(id).orElse(null);
    }

    public void addRoom(Room room) {
        if (room.getId() != null && getRoomById(room.getId()) != null) {
            throw new RoomAlreadyExistsException(ErrorMessages.ROOM_ALREADY_EXISTS.format(room.getId()));
        }
        repository.save(room);
    }

    public List<Room> getAllRooms() {
        return repository.findAll();
    }

    public void updateRoom(UUID id, Room room) {
        Room existingRoom = getRoomById(id);
        if (existingRoom == null) {
            throw new RoomNotFoundException(ErrorMessages.ROOM_NOT_FOUND.format(id));
        }
        existingRoom.setName(room.getName());
        existingRoom.setCapacity(room.getCapacity());
        existingRoom.setLocation(room.getLocation());
        existingRoom.setAvailable(room.getAvailable());

        repository.save(existingRoom);
    }

    public void deleteRoom(UUID id) {
        Room existingRoom = getRoomById(id);
        if (existingRoom == null) {
            throw new RoomNotFoundException(ErrorMessages.ROOM_NOT_FOUND.format(id));
        }
        repository.deleteById(id);
    }
}
