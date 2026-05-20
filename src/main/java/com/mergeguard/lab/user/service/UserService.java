package com.mergeguard.lab.user.service;

import org.springframework.stereotype.Service;

import com.mergeguard.lab.user.dto.UserResponse;
import com.mergeguard.lab.user.entity.User;
import com.mergeguard.lab.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("USER_NOT_FOUND"));

        return UserResponse.builder()
                .id(user.getId())
                .loginId(user.getLoginId())
                .displayName(user.getNickname())
                .profileStatus("ACTIVE")
                .build();
    }
}