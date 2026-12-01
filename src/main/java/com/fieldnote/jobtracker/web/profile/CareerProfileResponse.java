package com.fieldnote.jobtracker.web.profile;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import java.time.LocalDate;
import java.util.List;

public record CareerProfileResponse(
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
    public static CareerProfileResponse from(CareerProfile profile) {
        return new CareerProfileResponse(profile.position(), profile.company(),
                profile.companyDetails(), profile.currentCtc(), profile.expectedCtc(),
                profile.experienceYears(), profile.experienceStartDate(),
                profile.experienceDetails(), profile.currentLocation(), profile.expectedLocations());
    }
}
