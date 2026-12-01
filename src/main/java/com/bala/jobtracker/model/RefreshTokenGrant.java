package com.bala.jobtracker.model;

import java.time.Instant;

public record RefreshTokenGrant(String token, Instant expiresAt) { }
