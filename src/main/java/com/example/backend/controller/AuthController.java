package com.example.backend.controller;

import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.util.JwtUtil;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final UserRepository repo;

    public AuthController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return "Email already exists";
        }

        user.setRole("USER");
        repo.save(user);

        return "Registered Successfully";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {

        Map<String, String> res = new HashMap<>();

        User dbUser = repo.findByEmail(user.getEmail()).orElse(null);

        if (dbUser == null || !dbUser.getPassword().equals(user.getPassword())) {
            res.put("error", "Invalid email or password");
            return res;
        }

        String token = JwtUtil.generateToken(dbUser.getEmail());

        res.put("token", token);
        res.put("email", dbUser.getEmail());
        res.put("role", dbUser.getRole());

        return res;
    }
}