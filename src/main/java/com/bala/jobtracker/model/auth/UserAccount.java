package com.bala.jobtracker.model.auth;

import java.time.Instant;
import java.util.UUID;

public record UserAccount(UUID id, String email, String passwordHash, Instant createdAt) {
}
