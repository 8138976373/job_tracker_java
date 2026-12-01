package com.bala.jobtracker.repository;

import com.bala.jobtracker.model.UserAccount;
import java.util.Optional;

public interface AccountStore {
    Optional<UserAccount> findByEmail(String normalizedEmail);
    UserAccount create(String normalizedEmail, String passwordHash);
}
