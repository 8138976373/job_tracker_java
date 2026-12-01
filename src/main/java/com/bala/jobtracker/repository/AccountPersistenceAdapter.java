package com.bala.jobtracker.repository;

import com.bala.jobtracker.entities.UserAccountEntity;
import com.bala.jobtracker.model.UserAccount;
import com.bala.jobtracker.repository.AccountStore;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = true)
public class AccountPersistenceAdapter implements AccountStore {
    private final SpringUserAccountRepository repository;

    public AccountPersistenceAdapter(SpringUserAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<UserAccount> findByEmail(String normalizedEmail) {
        return repository.findByEmail(normalizedEmail).map(UserAccountEntity::toDomain);
    }

    @Override
    @Transactional
    public UserAccount create(String normalizedEmail, String passwordHash) {
        return repository.saveAndFlush(UserAccountEntity.create(normalizedEmail, passwordHash)).toDomain();
    }
}
