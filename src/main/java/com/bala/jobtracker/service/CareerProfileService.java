package com.bala.jobtracker.service;

import com.bala.jobtracker.model.profile.CareerProfile;
import java.util.UUID;

public interface CareerProfileService {
    CareerProfile get(UUID ownerId);
    CareerProfile save(CareerProfile profile);
}
