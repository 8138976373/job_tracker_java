package com.bala.jobtracker.repository.auth;

import com.bala.jobtracker.model.auth.UserAccount;
import java.util.Optional;

public interface AccountStore {
    Optional<UserAccount> findByEmail(String normalizedEmail);
    UserAccount create(String normalizedEmail, String passwordHash);
}
