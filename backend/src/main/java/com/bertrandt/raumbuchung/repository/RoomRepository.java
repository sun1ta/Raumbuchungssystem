package com.bertrandt.raumbuchung.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
