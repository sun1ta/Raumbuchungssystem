package com.bertrandt.raumbuchung.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByRoomIdAndDate(Long roomId, LocalDate date);
    List<Booking> findByRoomIdAndDateAndIdNot(
            Long roomId,
            LocalDate date,
            Long id);

    List<Booking> findByUserId(Long userId);
}



