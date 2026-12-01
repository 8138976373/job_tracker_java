package com.bala.jobtracker.model.auth;

import java.time.Instant;

public record AccessTokenGrant(String accessToken, Instant expiresAt) {
}
