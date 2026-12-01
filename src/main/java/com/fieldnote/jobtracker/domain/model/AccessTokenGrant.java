package com.fieldnote.jobtracker.domain.model;

import java.time.Instant;

public record AccessTokenGrant(String accessToken, Instant expiresAt) {
}
