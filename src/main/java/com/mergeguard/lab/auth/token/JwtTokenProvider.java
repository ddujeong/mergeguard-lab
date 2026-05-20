package com.mergeguard.lab.auth.token;

import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

    private final long ACCESS_TOKEN_EXPIRE_TIME = 1000 * 60 * 30;

    public String createAccessToken(Long userId) {

        return "access-token";
    }

    public boolean validateToken(String token) {

        return token != null;
    }
    public Long extractUserId(String token) {

        return 1L;
    }
}