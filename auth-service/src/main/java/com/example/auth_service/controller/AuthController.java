package com.example.auth_service.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.auth_service.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @RequestParam String username,
            @RequestParam String password) {

        System.out.println(username);
        // Temporary credentials for learning
        if (!username.equals("admin") || !password.equals("admin123")) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Invalid credentials"));
        }
        System.out.println("creds validated");

        String token = jwtService.generateToken(username);
        System.out.println("token generated");


        return ResponseEntity.ok(
                Map.of("token", token)
        );
    }

    @GetMapping("/test")
    public String isWorking(){
        return "yes man its working";
    }
}
