package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Booking;
import com.bertrandt.raumbuchung.model.Room;
import com.bertrandt.raumbuchung.repository.BookingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class BookingServiceTest {

    @Autowired
    private BookingService bookingService;

    @MockBean
    private BookingRepository bookingRepository;

    // GET METHODS

    @Test
    void shouldReturnAllBookings() {
        when(bookingRepository.findAll()).thenReturn(List.of(new Booking()));

        List<Booking> result = bookingService.getAll();

        assertEquals(1, result.size());
        verify(bookingRepository).findAll();
    }

    @Test
    void shouldReturnBookingsForUser() {
        when(bookingRepository.findByUserId(1L)).thenReturn(List.of(new Booking()));

        List<Booking> result = bookingService.getBookingsForUser(1L);

        assertEquals(1, result.size());
        verify(bookingRepository).findByUserId(1L);
    }

    // CREATE

    @Test
    void shouldCreateBookingWhenNoConflict() {

        Room room = new Room();
        room.setId(1L);

        Booking booking = new Booking();
        booking.setRoom(room);
        booking.setDate(LocalDate.now());
        booking.setStartTime(LocalTime.of(10, 0));
        booking.setEndTime(LocalTime.of(11, 0));

        when(bookingRepository.findByRoomIdAndDate(any(), any()))
                .thenReturn(List.of());

        when(bookingRepository.save(any())).thenReturn(booking);

        Booking result = bookingService.create(booking);

        assertNotNull(result);
        verify(bookingRepository).save(booking);
    }

    @Test
    void shouldThrowExceptionWhenCreatingWithConflict() {

        Room room = new Room();
        room.setId(1L);

        Booking existing = new Booking();
        existing.setRoom(room);
        existing.setDate(LocalDate.now());
        existing.setStartTime(LocalTime.of(10, 0));
        existing.setEndTime(LocalTime.of(12, 0));

        Booking newBooking = new Booking();
        newBooking.setRoom(room);
        newBooking.setDate(LocalDate.now());
        newBooking.setStartTime(LocalTime.of(11, 0));
        newBooking.setEndTime(LocalTime.of(13, 0));

        when(bookingRepository.findByRoomIdAndDate(any(), any()))
                .thenReturn(List.of(existing));

        assertThrows(IllegalStateException.class, () -> {
            bookingService.create(newBooking);
        });
    }

    // UPDATE

    @Test
    void shouldUpdateBookingWithoutConflict() {

        Room room = new Room();
        room.setId(1L);

        Booking existing = new Booking();
        existing.setId(1L);
        existing.setRoom(room);
        existing.setDate(LocalDate.now());
        existing.setStartTime(LocalTime.of(10, 0));
        existing.setEndTime(LocalTime.of(11, 0));

        Booking updated = new Booking();
        updated.setId(1L);
        updated.setRoom(room);
        updated.setDate(LocalDate.now());
        updated.setStartTime(LocalTime.of(11, 0));
        updated.setEndTime(LocalTime.of(12, 0));

        when(bookingRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(bookingRepository.findByRoomIdAndDateAndIdNot(any(), any(), any()))
                .thenReturn(List.of());

        when(bookingRepository.save(any())).thenReturn(existing);

        Booking result = bookingService.updateBooking(1L, updated);

        assertNotNull(result);
        verify(bookingRepository).save(existing);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingWithConflict() {

        Room room = new Room();
        room.setId(1L);

        Booking existing = new Booking();
        existing.setId(1L);
        existing.setRoom(room);
        existing.setDate(LocalDate.now());
        existing.setStartTime(LocalTime.of(9, 0));
        existing.setEndTime(LocalTime.of(10, 0));

        Booking blocking = new Booking();
        blocking.setId(2L);
        blocking.setRoom(room);
        blocking.setDate(existing.getDate());
        blocking.setStartTime(LocalTime.of(10, 0));
        blocking.setEndTime(LocalTime.of(12, 0));

        Booking updated = new Booking();
        updated.setId(1L);
        updated.setRoom(room);
        updated.setDate(existing.getDate());
        updated.setStartTime(LocalTime.of(11, 0));
        updated.setEndTime(LocalTime.of(13, 0));

        when(bookingRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(bookingRepository.findByRoomIdAndDateAndIdNot(
                1L, existing.getDate(), 1L))
                .thenReturn(List.of(blocking));

        assertThrows(IllegalStateException.class, () -> {
            bookingService.updateBooking(1L, updated);
        });
    }

    @Test
    void shouldThrowWhenBookingNotFound() {

        when(bookingRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        assertThrows(IllegalStateException.class, () -> {
            bookingService.updateBooking(1L, new Booking());
        });
    }

    // DELETE

    @Test
    void shouldDeleteBooking() {

        bookingService.deleteBooking(1L);

        verify(bookingRepository).deleteById(1L);
    }
}