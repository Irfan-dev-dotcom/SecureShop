package com.example.SecureShop.service;

import com.example.SecureShop.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JWTService {

    @Autowired
    private JwtUtil jwtUtil;

    public String generateToken(String username) {
        return jwtUtil.generateToken(username);
    }
    public boolean validateToken(String token, String username){
        return jwtUtil.isTokenValid(token,username);
    }
    public String extractUsername(String token){
        return jwtUtil.extractUsername(token);
    }
}
