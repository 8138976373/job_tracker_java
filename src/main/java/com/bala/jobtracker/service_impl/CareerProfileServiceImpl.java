package com.bala.jobtracker.service_impl;

import com.bala.jobtracker.service.CareerProfileService;
import com.bala.jobtracker.model.profile.CareerProfile;
import com.bala.jobtracker.repository.profile.CareerProfileStore;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class CareerProfileServiceImpl implements CareerProfileService {
    private final CareerProfileStore store;

    public CareerProfileServiceImpl(CareerProfileStore store) {
        this.store = store;
    }

    public CareerProfile get(UUID ownerId) {
        return store.findByOwnerId(ownerId).orElseGet(() -> CareerProfile.empty(ownerId));
    }

    public CareerProfile save(CareerProfile profile) {
        return store.save(profile);
    }
}
