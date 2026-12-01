package com.fieldnote.jobtracker.infrastructure.persistence;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import com.fieldnote.jobtracker.domain.port.CareerProfileStore;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class CareerProfilePersistenceAdapter implements CareerProfileStore {
    private final SpringCareerProfileRepository repository;

    public CareerProfilePersistenceAdapter(SpringCareerProfileRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<CareerProfile> findByOwnerId(UUID ownerId) {
        return repository.findById(ownerId).map(CareerProfileEntity::toDomain);
    }

    @Override
    public CareerProfile save(CareerProfile profile) {
        return repository.save(CareerProfileEntity.from(profile)).toDomain();
    }
}
