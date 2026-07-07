package com.bertrandt.raumbuchung.controller;

import com.bertrandt.raumbuchung.model.RoomEquipment;
import com.bertrandt.raumbuchung.service.RoomEquipmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-equipment")
@CrossOrigin("*")
public class RoomEquipmentController {

    private final RoomEquipmentService service;

    public RoomEquipmentController(RoomEquipmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoomEquipment> getAll() {
        return service.getAll();
    }

    @PostMapping
    public RoomEquipment create(@RequestBody RoomEquipment roomEquipment) {
        return service.create(roomEquipment);
    }
}
