package com.amplinova.crm.controller;

import com.amplinova.crm.dto.*;
import com.amplinova.crm.dto.auth.LoginRequest;
import com.amplinova.crm.dto.auth.LoginResponse;
import com.amplinova.crm.dto.auth.RegisterUserRequest;
import com.amplinova.crm.dto.auth.SetPasswordRequest;
import com.amplinova.crm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterUserRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

    @PostMapping("/set-password")
    public ResponseEntity<ApiResponse> setPassword(@RequestBody SetPasswordRequest request) {
        return ResponseEntity.ok(userService.setPassword(request));
    }
}
