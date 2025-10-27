package com.crrs.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.Date;
import java.util.UUID;

import com.crrs.constant.ReservationStatus;

@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "Room ID cannot be null")
    @Column(nullable = false)
    private UUID roomId;

    @NotBlank(message = "User email cannot be empty")
    @Email(message = "User email must be valid")
    @Column(nullable = false)
    private String userEmail;

    @NotNull(message = "Start date cannot be null")
    @Column(nullable = false)
    private Date startDate;

    @NotNull(message = "End date cannot be null")
    @Column(nullable = false)
    private Date endDate;

    @NotNull(message = "Status cannot be null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    public Reservation() {
    }

    public Reservation(UUID id, UUID roomId, String userEmail, Date startDate, Date endDate, ReservationStatus status) {
        this.id = id;
        this.roomId = roomId;
        this.userEmail = userEmail;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", roomId=" + roomId +
                ", userEmail='" + userEmail + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", status='" + status + '\'' +
                '}';
    }
}
