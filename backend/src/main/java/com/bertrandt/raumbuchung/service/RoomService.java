package com.bertrandt.raumbuchung.service;

import com.bertrandt.raumbuchung.model.Room;
import com.bertrandt.raumbuchung.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public List<Room> getAll() {
        return repo.findAll();
    }

    public Room create(Room room) {
        return repo.save(room);
    }
}
