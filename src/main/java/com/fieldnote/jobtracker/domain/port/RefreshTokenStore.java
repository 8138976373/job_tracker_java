package com.fieldnote.jobtracker.domain.port;

import com.fieldnote.jobtracker.domain.model.RefreshTokenGrant;
import com.fieldnote.jobtracker.domain.model.UserAccount;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenStore {
    RefreshTokenGrant issue(UUID accountId, Instant expiresAt);
    Optional<Rotation> rotate(String presentedToken, Instant now, Instant expiresAt);
    void revoke(String presentedToken, Instant now);

    record Rotation(UserAccount account, RefreshTokenGrant refreshToken) { }
}
