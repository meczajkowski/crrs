package com.crrs.repository;

import com.crrs.model.Room;
import java.util.List;

public interface RoomRepository {
    void save(Room room);
    
    Room findById(Long id);
    
    List<Room> findAll();
    
    void update(Long id, Room room);
    
    void delete(Long id);
}
