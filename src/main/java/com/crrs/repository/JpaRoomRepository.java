package com.crrs.repository;

import com.crrs.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface JpaRoomRepository extends JpaRepository<Room, UUID> {
}
