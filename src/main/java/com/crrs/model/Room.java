package com.crrs.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.UUID;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Room name cannot be empty")
    @Size(min = 3, max = 100, message = "Room name must be between 3 and 100 characters")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Capacity cannot be null")
    @Min(value = 1, message = "Capacity must be at least 1")
    @Max(value = 1000, message = "Capacity cannot exceed 1000")
    @Column(nullable = false)
    private Integer capacity;

    @NotBlank(message = "Location cannot be empty")
    @Column(nullable = false)
    private String location;

    @NotNull(message = "Available status cannot be null")
    @Column(nullable = false)
    private Boolean available;

    public Room() {
    }

    public Room(UUID id, String name, Integer capacity, String location, Boolean available) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.location = location;
        this.available = available;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getLocation() {
        return location;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", location='" + location + '\'' +
                ", available=" + available +
                '}';
    }
}
