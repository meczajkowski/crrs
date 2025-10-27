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

import com.crrs.dto.RoomDTO;
import com.crrs.mapper.RoomMapper;
import com.crrs.model.Room;
import com.crrs.usecase.RoomManagementUseCase;

@RestController
@RequestMapping("/api/rooms")
@Tag(name = "Rooms", description = "API for managing conference rooms")
public class RoomController {

    @Autowired
    private RoomManagementUseCase roomManagementUseCase;

    @Autowired
    private RoomMapper roomMapper;

    @GetMapping
    @Operation(summary = "Get all rooms", description = "Returns a list of all available conference rooms")
    @ApiResponse(responseCode = "200", description = "Rooms retrieved successfully")
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        List<RoomDTO> rooms = roomManagementUseCase.getAllRooms()
                .stream()
                .map(roomMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room by ID", description = "Returns details of a specific room")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Room found"),
            @ApiResponse(responseCode = "404", description = "Room not found")
    })
    public ResponseEntity<RoomDTO> getRoomById(@PathVariable("id") UUID id) {
        Room room = roomManagementUseCase.getRoomById(id);
        RoomDTO roomDTO = roomMapper.toDTO(room);

        return ResponseEntity.ok(roomDTO);
    }

    @PostMapping
    @Operation(summary = "Create new room", description = "Creates a new conference room in the database")
    @ApiResponse(responseCode = "201", description = "Room created successfully")
    public ResponseEntity<RoomDTO> createRoom(@RequestBody RoomDTO roomDTO) {
        Room room = roomMapper.toEntity(roomDTO);
        roomManagementUseCase.createRoom(room);
        Room savedRoom = roomManagementUseCase.getRoomById(room.getId());
        RoomDTO savedRoomDTO = roomMapper.toDTO(savedRoom);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedRoomDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update room", description = "Updates an existing room")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Room updated successfully"),
            @ApiResponse(responseCode = "404", description = "Room not found")
    })
    public ResponseEntity<RoomDTO> updateRoom(
            @PathVariable("id") UUID id,
            @RequestBody RoomDTO roomDTO) {

        Room room = roomMapper.toEntity(roomDTO);
        roomManagementUseCase.updateRoom(id, room);
        Room updatedRoom = roomManagementUseCase.getRoomById(id);
        RoomDTO updatedRoomDTO = roomMapper.toDTO(updatedRoom);

        return ResponseEntity.ok(updatedRoomDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete room", description = "Deletes a room from the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Room deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Room not found")
    })
    public ResponseEntity<Void> deleteRoom(@PathVariable("id") UUID id) {
        roomManagementUseCase.deleteRoom(id);

        return ResponseEntity.noContent().build();
    }
}
