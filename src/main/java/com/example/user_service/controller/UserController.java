package com.example.user_service.controller;

import com.example.user_service.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final Map<Long, User> users = new ConcurrentHashMap<>();

    public UserController() {
        users.put(1L, new User(1L, "Alice"));
        users.put(2L, new User(2L, "Bob"));
        users.put(3L, new User(3L, "Ermek"));
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user;
    }
}
