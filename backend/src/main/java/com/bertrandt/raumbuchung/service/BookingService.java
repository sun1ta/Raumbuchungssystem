package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Booking;
import com.bertrandt.raumbuchung.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository repo;

    public BookingService(BookingRepository repo) {
        this.repo = repo;
    }

    public List<Booking> getAll() {
        return repo.findAll();
    }

    public List<Booking> getBookingsForUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Booking create(Booking booking) {

        if (hasConflict(
                booking.getRoom().getId(),
                booking.getDate(),
                booking.getStartTime(),
                booking.getEndTime(),
                null
        )) {
            throw new IllegalStateException(
                    "Raum ist im gewünschten Zeitraum bereits belegt");
        }

        return repo.save(booking);
    }

    public Booking updateBooking(Long bookingId, Booking updatedBooking) {

        Booking existing = repo.findById(bookingId)
                .orElseThrow(() -> new IllegalStateException("Buchung nicht gefunden"));

        if (hasConflict(
                updatedBooking.getRoom().getId(),
                updatedBooking.getDate(),
                updatedBooking.getStartTime(),
                updatedBooking.getEndTime(),
                bookingId
        )) {
            throw new IllegalStateException(
                    "Raum ist im gewünschten Zeitraum bereits belegt");
        }

        existing.setTitle(updatedBooking.getTitle());
        existing.setDate(updatedBooking.getDate());
        existing.setStartTime(updatedBooking.getStartTime());
        existing.setEndTime(updatedBooking.getEndTime());
        existing.setParticipants(updatedBooking.getParticipants());

        return repo.save(existing);
    }

    private boolean hasConflict(
            Long roomId,
            LocalDate date,
            LocalTime start,
            LocalTime end,
            Long excludeBookingId) {

        List<Booking> bookings;

        if (excludeBookingId == null) {
            bookings = repo.findByRoomIdAndDate(roomId, date);
        } else {
            bookings = repo.findByRoomIdAndDateAndIdNot(
                    roomId,
                    date,
                    excludeBookingId);
        }

        for (Booking b : bookings) {
            boolean overlap = end.isAfter(b.getStartTime())
                    && start.isBefore(b.getEndTime());

            if (overlap) {
                return true;
            }
        }

        return false;
    }

    public void deleteBooking(Long id) {
        repo.deleteById(id);
    }
}
