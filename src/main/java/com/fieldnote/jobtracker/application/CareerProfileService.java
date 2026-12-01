package com.fieldnote.jobtracker.application;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import com.fieldnote.jobtracker.domain.port.CareerProfileStore;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CareerProfileService {
    private final CareerProfileStore store;

    public CareerProfileService(CareerProfileStore store) {
        this.store = store;
    }

    public CareerProfile get(UUID ownerId) {
        return store.findByOwnerId(ownerId).orElseGet(() -> CareerProfile.empty(ownerId));
    }

    public CareerProfile save(CareerProfile profile) {
        return store.save(profile);
    }
}
