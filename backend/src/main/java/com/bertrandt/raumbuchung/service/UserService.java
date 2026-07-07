package com.bertrandt.raumbuchung.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bertrandt.raumbuchung.model.User;
import com.bertrandt.raumbuchung.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAll() {
        return repository.findAll();
    }

    public User create(User user) {
        return repository.save(user);
    }
}