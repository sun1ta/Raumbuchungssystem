package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Equipment;
import com.bertrandt.raumbuchung.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {

    private final EquipmentRepository repo;

    public EquipmentService(EquipmentRepository repo) {
        this.repo = repo;
    }

    public List<Equipment> getAll() {
        return repo.findAll();
    }

    public Equipment create(Equipment equipment) {
        return repo.save(equipment);
    }
}

