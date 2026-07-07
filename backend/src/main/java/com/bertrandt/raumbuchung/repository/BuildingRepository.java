package com.bertrandt.raumbuchung.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.Building;

public interface BuildingRepository extends JpaRepository<Building, Long> {
}
