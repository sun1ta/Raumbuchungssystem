package com.bertrandt.raumbuchung.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bertrandt.raumbuchung.model.User;
import com.bertrandt.raumbuchung.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);
    }
}