package com.fieldnote.jobtracker.domain.port;

import com.fieldnote.jobtracker.domain.model.UserAccount;
import java.util.Optional;

public interface AccountStore {
    Optional<UserAccount> findByEmail(String normalizedEmail);
    UserAccount create(String normalizedEmail, String passwordHash);
}
