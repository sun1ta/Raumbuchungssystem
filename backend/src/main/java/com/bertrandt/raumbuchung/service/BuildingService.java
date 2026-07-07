package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Building;
import com.bertrandt.raumbuchung.repository.BuildingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuildingService {

    private final BuildingRepository repo;

    public BuildingService(BuildingRepository repo) {
        this.repo = repo;
    }

    public List<Building> getAll() {
        return repo.findAll();
    }

    public Building create(Building building) {
        return repo.save(building);
    }
}