package com.fieldnote.jobtracker.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "refresh_token")
public class RefreshTokenEntity {
    @Id
    private UUID id;
    @Column(name = "account_id", nullable = false)
    private UUID accountId;
    @Column(name = "token_hash", nullable = false, unique = true, length = 64)
    private String tokenHash;
    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;
    @Column(name = "revoked_at")
    private Instant revokedAt;

    protected RefreshTokenEntity() { }

    static RefreshTokenEntity create(UUID accountId, String tokenHash, Instant expiresAt) {
        var entity = new RefreshTokenEntity();
        entity.id = UUID.randomUUID();
        entity.accountId = accountId;
        entity.tokenHash = tokenHash;
        entity.expiresAt = expiresAt;
        return entity;
    }

    UUID accountId() { return accountId; }
    Instant expiresAt() { return expiresAt; }
    boolean isUsableAt(Instant now) { return revokedAt == null && expiresAt.isAfter(now); }
    void revokeAt(Instant now) { revokedAt = now; }
}
