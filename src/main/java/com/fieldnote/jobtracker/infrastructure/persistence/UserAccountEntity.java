package com.fieldnote.jobtracker.infrastructure.persistence;

import com.fieldnote.jobtracker.domain.model.UserAccount;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "app_user")
public class UserAccountEntity {
    @Id private UUID id;
    @Column(nullable = false, unique = true, length = 320) private String email;
    @Column(name = "password_hash", nullable = false, length = 100) private String passwordHash;
    @Column(name = "created_at", nullable = false) private Instant createdAt;

    protected UserAccountEntity() { }

    static UserAccountEntity create(String email, String passwordHash) {
        var entity = new UserAccountEntity();
        entity.id = UUID.randomUUID();
        entity.email = email;
        entity.passwordHash = passwordHash;
        entity.createdAt = Instant.now();
        return entity;
    }

    UserAccount toDomain() { return new UserAccount(id, email, passwordHash, createdAt); }
}
