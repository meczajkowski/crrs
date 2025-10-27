package com.crrs.repository;

import com.crrs.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface JpaReservationRepository extends JpaRepository<Reservation, UUID> {
}
