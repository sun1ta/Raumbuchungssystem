package com.bertrandt.raumbuchung.controller;

import com.bertrandt.raumbuchung.model.Booking;
import com.bertrandt.raumbuchung.model.Room;
import com.bertrandt.raumbuchung.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookingService bookingService;

    // ======================
    // GET ALL
    // ======================

    @Test
    void shouldReturnAllBookings() throws Exception {

        when(bookingService.getAll()).thenReturn(List.of(new Booking()));

        mockMvc.perform(get("/api/bookings"))
                .andExpect(status().isOk());
    }

    // ======================
    // GET MY BOOKINGS
    // ======================

    @Test
    void shouldReturnBookingsForUser() throws Exception {

        when(bookingService.getBookingsForUser(1L))
                .thenReturn(List.of(new Booking()));

        mockMvc.perform(get("/api/bookings/my")
                .param("userId", "1"))
                .andExpect(status().isOk());

        verify(bookingService).getBookingsForUser(1L);
    }

    // ======================
    // CREATE
    // ======================

    @Test
    void shouldCreateBooking() throws Exception {

        when(bookingService.create(any())).thenReturn(new Booking());

        mockMvc.perform(post("/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                            {
                                "title": "Meeting",
                                "date": "2026-06-01",
                                "startTime": "10:00",
                                "endTime": "11:00",
                                "participants": 5,
                                "room": { "id": 1 }
                            }
                        """))
                .andExpect(status().isOk());

        verify(bookingService).create(any());
    }

    // ======================
    // UPDATE
    // ======================

    @Test
    void shouldUpdateBooking() throws Exception {

        when(bookingService.updateBooking(eq(1L), any()))
                .thenReturn(new Booking());

        mockMvc.perform(put("/api/bookings/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                            {
                                "title": "Updated",
                                "date": "2026-06-01",
                                "startTime": "11:00",
                                "endTime": "12:00",
                                "participants": 4,
                                "room": { "id": 1 }
                            }
                        """))
                .andExpect(status().isOk());

        verify(bookingService).updateBooking(eq(1L), any());
    }

    // ======================
    // UPDATE ERROR (Konflikt)
    // ======================

    @Test
    void shouldReturnErrorWhenUpdateFails() throws Exception {

        doThrow(new IllegalStateException())
                .when(bookingService).updateBooking(eq(1L), any());

        assertThrows(Exception.class, () -> {

            mockMvc.perform(put("/api/bookings/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                                {
                                    "title": "Conflict",
                                    "date": "2026-06-01",
                                    "startTime": "10:00",
                                    "endTime": "12:00",
                                    "participants": 3,
                                    "room": { "id": 1 }
                                }
                            """));
        });
    }

    // ======================
    // DELETE
    // ======================

    @Test
    void shouldDeleteBooking() throws Exception {

        mockMvc.perform(delete("/api/bookings/1"))
                .andExpect(status().isOk());

        verify(bookingService).deleteBooking(1L);
    }
}
