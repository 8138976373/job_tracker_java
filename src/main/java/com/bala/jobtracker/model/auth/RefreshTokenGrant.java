package com.bala.jobtracker.model.auth;

import java.time.Instant;

public record RefreshTokenGrant(String token, Instant expiresAt) { }
