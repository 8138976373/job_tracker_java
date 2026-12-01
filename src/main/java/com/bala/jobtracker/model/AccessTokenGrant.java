package com.bala.jobtracker.model;

import java.time.Instant;

public record AccessTokenGrant(String accessToken, Instant expiresAt) {
}
