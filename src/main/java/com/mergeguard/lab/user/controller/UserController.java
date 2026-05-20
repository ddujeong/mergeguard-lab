package com.mergeguard.lab.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.mergeguard.lab.common.response.ApiResponse;
import com.mergeguard.lab.user.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/{id}")
    public ApiResponse<?> getUser(@PathVariable Long id) {

        return ApiResponse.success(
                userService.getUser(id)
        );
    }
    @GetMapping("/users/{id}/summary")
    public ApiResponse<?> getUserSummary(@PathVariable Long id) {

        return ApiResponse.success(
                userService.getUser(id)
        );
    }
}