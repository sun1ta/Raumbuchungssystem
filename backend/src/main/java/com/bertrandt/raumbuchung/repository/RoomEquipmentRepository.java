package com.bertrandt.raumbuchung.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.RoomEquipment;

public interface RoomEquipmentRepository extends JpaRepository<RoomEquipment, Long> {
}

