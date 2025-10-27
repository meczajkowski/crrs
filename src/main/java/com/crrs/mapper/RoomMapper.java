package com.crrs.mapper;

import com.crrs.dto.RoomDTO;
import com.crrs.model.Room;
import org.springframework.stereotype.Component;

@Component
public class RoomMapper {

    public RoomDTO toDTO(Room room) {
        if (room == null) {
            return null;
        }
        return new RoomDTO(
                room.getId(),
                room.getName(),
                room.getCapacity(),
                room.getLocation(),
                room.getAvailable());
    }

    public Room toEntity(RoomDTO dto) {
        if (dto == null) {
            return null;
        }

        Room room = new Room();
        room.setName(dto.getName());
        room.setCapacity(dto.getCapacity());
        room.setLocation(dto.getLocation());
        room.setAvailable(dto.getAvailable());
        return room;
    }
}
