package com.bala.jobtracker.repository.auth;

import com.bala.jobtracker.model.auth.RefreshTokenGrant;
import com.bala.jobtracker.model.auth.UserAccount;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenStore {
    RefreshTokenGrant issue(UUID accountId, Instant expiresAt);
    Optional<Rotation> rotate(String presentedToken, Instant now, Instant expiresAt);
    void revoke(String presentedToken, Instant now);

    record Rotation(UserAccount account, RefreshTokenGrant refreshToken) { }
}
