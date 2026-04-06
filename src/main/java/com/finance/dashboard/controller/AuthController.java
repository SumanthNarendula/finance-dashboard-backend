package com.finance.dashboard.controller;
import com.finance.dashboard.dto.LoginRequest;
import com.finance.dashboard.dto.LoginResponse;
import com.finance.dashboard.entity.User;
import com.finance.dashboard.repository.UserRepository;
import com.finance.dashboard.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	private final PasswordEncoder passwordEncoder;

    private final UserRepository repo;
    private final JwtUtil jwt;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);
    }
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        User db = repo.findByEmail(request.getEmail()).orElseThrow();

        if (!passwordEncoder.matches(request.getPassword(), db.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwt.generateToken(db.getEmail());

        return new LoginResponse(token, db.getRole().name());
    }
    
    
}