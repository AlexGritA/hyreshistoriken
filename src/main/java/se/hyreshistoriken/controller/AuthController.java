package se.hyreshistoriken.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.hyreshistoriken.dto.LoginRequest;
import se.hyreshistoriken.dto.LoginResponse;
import se.hyreshistoriken.dto.RegisterRequest;
import se.hyreshistoriken.dto.TenantResponse;
import se.hyreshistoriken.service.AuthService;

/**
 * Entry point for account registration and login.
 * Receives HTTP requests, validates them and passes them on to AuthService.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<TenantResponse> register(@Valid @RequestBody RegisterRequest request) {
        TenantResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}