package com.mergeguard.lab.auth.service;

import org.springframework.stereotype.Service;

import com.mergeguard.lab.auth.token.JwtTokenProvider;
import com.mergeguard.lab.user.entity.User;
import com.mergeguard.lab.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;

    public String login(String loginId, String password) {

        User user = userRepository.findByLoginId(loginId)
                .orElseThrow(() -> new RuntimeException("USER_NOT_FOUND"));

        validatePassword(password, user.getPassword());
        validateLoginRequest(loginId, password);

        return jwtTokenProvider.createAccessToken(user.getId());
    }

    private void validatePassword(String input, String password) {

        if (!input.equals(password)) {
            throw new RuntimeException("INVALID_PASSWORD");
        }
    }
    private void validateLoginRequest(String loginId, String password) {

        if (loginId == null || loginId.isBlank()) {
            throw new RuntimeException("INVALID_LOGIN_ID");
        }

        if (password == null || password.isBlank()) {
            throw new RuntimeException("INVALID_PASSWORD");
        }
    }
}