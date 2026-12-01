package com.fieldnote.jobtracker.domain.model;

import java.time.Instant;

public record RefreshTokenGrant(String token, Instant expiresAt) { }
