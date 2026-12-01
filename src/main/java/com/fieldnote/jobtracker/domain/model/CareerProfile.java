package com.fieldnote.jobtracker.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CareerProfile(
        UUID ownerId,
        String position,
        String company,
        String companyDetails,
        String currentCtc,
        String expectedCtc,
        String experienceYears,
        LocalDate experienceStartDate,
        List<String> experienceDetails,
        String currentLocation,
        List<String> expectedLocations) {
    public CareerProfile {
        experienceDetails = List.copyOf(experienceDetails);
        expectedLocations = List.copyOf(expectedLocations);
    }

    public static CareerProfile empty(UUID ownerId) {
        return new CareerProfile(ownerId, "", "", "", "", "", "", null,
                List.of(), "", List.of());
    }
}
