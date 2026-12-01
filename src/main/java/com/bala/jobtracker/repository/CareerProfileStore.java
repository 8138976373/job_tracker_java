package com.bala.jobtracker.repository;

import com.bala.jobtracker.model.CareerProfile;
import java.util.Optional;
import java.util.UUID;

public interface CareerProfileStore {
    Optional<CareerProfile> findByOwnerId(UUID ownerId);
    CareerProfile save(CareerProfile profile);
}
