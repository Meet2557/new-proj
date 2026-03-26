package com.airfranceklm.controller;

import com.airfranceklm.service.AuthService;
import com.airfranceklm.util.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {    private final AuthService service;
    public AuthController(AuthService service) { this.service = service; }
    @PostMapping("/register")
    public ApiResponse<?> register() { return ApiResponse.ok(service.execute("register"), "Success"); }
    @PostMapping("/login")
    public ApiResponse<?> login() { return ApiResponse.ok(service.execute("login"), "Success"); }
    @PostMapping("/refresh")
    public ApiResponse<?> refresh() { return ApiResponse.ok(service.execute("refresh"), "Success"); }
    @PostMapping("/logout")
    public ApiResponse<?> logout() { return ApiResponse.ok(service.execute("logout"), "Success"); }
    @PostMapping("/forgot-password")
    public ApiResponse<?> forgotpassword() { return ApiResponse.ok(service.execute("forgot-password"), "Success"); }
    @PostMapping("/reset-password")
    public ApiResponse<?> resetpassword() { return ApiResponse.ok(service.execute("reset-password"), "Success"); }
    @PostMapping("/me")
    public ApiResponse<?> me() { return ApiResponse.ok(service.execute("me"), "Success"); }
    @PutMapping("/me-update")
    public ApiResponse<?> meupdate() { return ApiResponse.ok(service.execute("me-update"), "Success"); }
}