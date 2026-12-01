package com.fieldnote.jobtracker.domain.port;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import java.util.Optional;
import java.util.UUID;

public interface CareerProfileStore {
    Optional<CareerProfile> findByOwnerId(UUID ownerId);
    CareerProfile save(CareerProfile profile);
}
