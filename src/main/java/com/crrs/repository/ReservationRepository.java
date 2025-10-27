package com.crrs.repository;

import com.crrs.model.Reservation;
import java.util.List;

public interface ReservationRepository {
    void save(Reservation reservation);
    
    Reservation findById(Long id);
    
    List<Reservation> findAll();
    
    void update(Long id, Reservation reservation);
    
    void delete(Long id);
}
