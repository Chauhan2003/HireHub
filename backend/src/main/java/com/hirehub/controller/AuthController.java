package com.hirehub.controller;

import com.hirehub.dto.GenericResponse;
import com.hirehub.dto.LoginRequest;
import com.hirehub.dto.auth.RegisterRequest;
import com.hirehub.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<GenericResponse<?>> register(@RequestBody RegisterRequest request) {

        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<GenericResponse<?>> login(@RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
}