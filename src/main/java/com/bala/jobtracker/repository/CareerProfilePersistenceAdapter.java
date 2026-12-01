package com.bala.jobtracker.repository;

import com.bala.jobtracker.entities.CareerProfileEntity;
import com.bala.jobtracker.model.CareerProfile;
import com.bala.jobtracker.repository.CareerProfileStore;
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
