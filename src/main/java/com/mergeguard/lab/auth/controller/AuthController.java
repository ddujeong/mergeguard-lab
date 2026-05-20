package com.mergeguard.lab.auth.controller;

import org.springframework.web.bind.annotation.*;

import com.mergeguard.lab.auth.service.AuthService;
import com.mergeguard.lab.common.response.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<?> login(
            @RequestParam String loginId,
            @RequestParam String password
    ) {

        return ApiResponse.success(
                authService.login(loginId, password)
        );
    }
}