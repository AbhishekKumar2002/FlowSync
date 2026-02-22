package com.example.flowsync.controller;

import com.example.flowsync.entity.User;
import com.example.flowsync.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;

    @PostMapping
    public User createUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role){
        return userService.createUser(name, email, password, role);
    }
}