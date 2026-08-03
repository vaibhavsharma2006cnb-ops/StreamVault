package com.streamvault.backend.controller;

import com.streamvault.backend.dto.RegisterRequest;
import com.streamvault.backend.entity.User;
import com.streamvault.backend.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User register(@Valid @RequestBody RegisterRequest request) {

        return userService.register(request);

    }
}