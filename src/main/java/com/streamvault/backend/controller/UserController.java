package com.streamvault.backend.controller;

import com.streamvault.backend.dto.LoginRequest;
import com.streamvault.backend.dto.LoginResponse;
import com.streamvault.backend.dto.RegisterRequest;
import com.streamvault.backend.dto.UserResponse;
import com.streamvault.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return userService.login(request);
    }
}