package com.bala.jobtracker.repository;

import com.bala.jobtracker.entities.UserAccountEntity;
import com.bala.jobtracker.entities.RefreshTokenEntity;
import com.bala.jobtracker.model.RefreshTokenGrant;
import com.bala.jobtracker.model.UserAccount;
import com.bala.jobtracker.repository.RefreshTokenStore;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class RefreshTokenPersistenceAdapter implements RefreshTokenStore {
    private final SpringRefreshTokenRepository tokens;
    private final SpringUserAccountRepository accounts;
    private final SecureRandom secureRandom = new SecureRandom();

    public RefreshTokenPersistenceAdapter(SpringRefreshTokenRepository tokens,
            SpringUserAccountRepository accounts) {
        this.tokens = tokens;
        this.accounts = accounts;
    }

    @Override
    @Transactional
    public RefreshTokenGrant issue(UUID accountId, Instant expiresAt) {
        return create(accountId, expiresAt);
    }

    @Override
    @Transactional
    public Optional<Rotation> rotate(String presentedToken, Instant now, Instant expiresAt) {
        if (presentedToken == null || presentedToken.isBlank()) return Optional.empty();
        var token = tokens.findByTokenHashForUpdate(hash(presentedToken));
        if (token.isEmpty() || !token.get().isUsableAt(now)) return Optional.empty();

        var current = token.get();
        var account = accounts.findById(current.accountId()).map(UserAccountEntity::toDomain);
        if (account.isEmpty()) return Optional.empty();
        current.revokeAt(now);
        var replacement = create(current.accountId(), expiresAt);
        return Optional.of(new Rotation(account.get(), replacement));
    }

    @Override
    @Transactional
    public void revoke(String presentedToken, Instant now) {
        if (presentedToken == null || presentedToken.isBlank()) return;
        tokens.findByTokenHashForUpdate(hash(presentedToken))
                .filter(token -> token.isUsableAt(now))
                .ifPresent(token -> token.revokeAt(now));
    }

    private RefreshTokenGrant create(UUID accountId, Instant expiresAt) {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        String rawToken = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        tokens.save(RefreshTokenEntity.create(accountId, hash(rawToken), expiresAt));
        return new RefreshTokenGrant(rawToken, expiresAt);
    }

    private static String hash(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (java.security.NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 is not available.", exception);
        }
    }
}
