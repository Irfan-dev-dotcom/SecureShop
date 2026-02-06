package com.example.SecureShop.controller;

import com.example.SecureShop.dto.JwtResponse;
import com.example.SecureShop.dto.RegisterRequest;
import com.example.SecureShop.service.JWTService;
import com.example.SecureShop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.naming.AuthenticationException;

public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        userService.registerUser(request);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        try {
            authManager.authenticate((
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()))
            );
            String token = jwtService.generateToken((request.getUsername()));
            return ResponseEntity.ok(new JwtResponse(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body(new JwtResponse("Invalid credentials"));
        }
    }
}

