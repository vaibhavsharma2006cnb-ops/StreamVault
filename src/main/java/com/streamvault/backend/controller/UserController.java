package com.streamvault.backend.controller;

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
}