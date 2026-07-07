package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.RoomEquipment;
import com.bertrandt.raumbuchung.repository.RoomEquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomEquipmentService {

    private final RoomEquipmentRepository repository;

    public RoomEquipmentService(RoomEquipmentRepository repository) {
        this.repository = repository;
    }

    public List<RoomEquipment> getAll() {
        return repository.findAll();
    }

    public RoomEquipment create(RoomEquipment roomEquipment) {
        return repository.save(roomEquipment);
    }
}