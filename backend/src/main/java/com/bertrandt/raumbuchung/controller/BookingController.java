package com.bertrandt.raumbuchung.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bertrandt.raumbuchung.model.Booking;
import com.bertrandt.raumbuchung.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin("*")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Booking> getAll() {
        return service.getAll();
    }

    @GetMapping("/my")
    public List<Booking> getMyBookings(@RequestParam Long userId) {
        return service.getBookingsForUser(userId);
    }

    @PostMapping
    public Booking create(@RequestBody Booking booking) {
        return service.create(booking);
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable Long id,
            @RequestBody Booking booking) {
        return service.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        service.deleteBooking(id);
    }
}