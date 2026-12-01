package com.bala.jobtracker.controller.auth;

import java.time.Instant;
import java.util.UUID;

public record AuthResponse(UUID id, String email, String accessToken, Instant expiresAt,
        String refreshToken, Instant refreshTokenExpiresAt) {
}
