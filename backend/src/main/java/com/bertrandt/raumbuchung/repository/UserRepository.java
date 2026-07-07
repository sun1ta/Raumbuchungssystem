package com.bertrandt.raumbuchung.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bertrandt.raumbuchung.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

