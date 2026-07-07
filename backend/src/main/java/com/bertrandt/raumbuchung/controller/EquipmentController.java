package com.bertrandt.raumbuchung.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bertrandt.raumbuchung.model.Equipment;
import com.bertrandt.raumbuchung.service.EquipmentService;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin("*")
public class EquipmentController {

    private final EquipmentService service;

    public EquipmentController(EquipmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipment> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Equipment create(@RequestBody Equipment equipment) {
        return service.create(equipment);
    }
}