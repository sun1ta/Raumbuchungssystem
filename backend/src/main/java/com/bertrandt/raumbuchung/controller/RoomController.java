package com.bertrandt.raumbuchung.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bertrandt.raumbuchung.model.Room;
import com.bertrandt.raumbuchung.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin("*")
public class RoomController {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @GetMapping
    public List<Room> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Room create(@RequestBody Room room) {
        return service.create(room);
    }
}