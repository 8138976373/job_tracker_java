package com.bala.jobtracker.model.auth;

import java.time.Instant;
import java.util.UUID;

public record AuthenticatedAccount(UUID id, String email, String accessToken, Instant expiresAt,
        String refreshToken, Instant refreshTokenExpiresAt) {
}
