package com.example.SecureShop.controller;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityResult;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/profile")
    public String profile(){
        return "User Profile - Authenticated";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminAccess(){
        return "Admin Access Only";
    }
}
