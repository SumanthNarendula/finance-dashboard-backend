package com.finance.dashboard.controller;

import com.finance.dashboard.entity.User;
import com.finance.dashboard.dto.ResetPasswordRequest;
import com.finance.dashboard.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;



@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(@RequestBody User user) {
        return service.create(user);
    }
    
    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }
    @PutMapping("/reset-password")
    public String resetPassword(@RequestBody ResetPasswordRequest request) {

        service.resetPassword(request.getEmail(), request.getNewPassword());

        return "Password updated successfully";
    }
}