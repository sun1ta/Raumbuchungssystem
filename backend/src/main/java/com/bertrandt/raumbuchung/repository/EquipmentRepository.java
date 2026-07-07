package com.bertrandt.raumbuchung.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}

