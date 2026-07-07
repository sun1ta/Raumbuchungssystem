package com.bertrandt.raumbuchung.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bertrandt.raumbuchung.model.Building;
import com.bertrandt.raumbuchung.service.BuildingService;

@RestController
@RequestMapping("/api/buildings")
@CrossOrigin("*")
public class BuildingController {

    private final BuildingService service;

    public BuildingController(BuildingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Building> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Building create(@RequestBody Building building) {
        return service.create(building);
    }
}
