package com.fieldnote.jobtracker.web.profile;

import com.fieldnote.jobtracker.domain.model.CareerProfile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record CareerProfileRequest(
        @NotNull @Size(max = 160) String position,
        @NotNull @Size(max = 160) String company,
        @NotNull @Size(max = 2000) String companyDetails,
        @NotNull @Size(max = 100) String currentCtc,
        @NotNull @Size(max = 100) String expectedCtc,
        @NotNull @Size(max = 80) String experienceYears,
        LocalDate experienceStartDate,
        @NotNull @Size(max = 50) List<@NotBlank @Size(max = 500) String> experienceDetails,
        @NotNull @Size(max = 160) String currentLocation,
        @NotNull @Size(max = 30) List<@NotBlank @Size(max = 160) String> expectedLocations) {
    public CareerProfile toDomain(UUID ownerId) {
        return new CareerProfile(ownerId, position, company, companyDetails, currentCtc,
                expectedCtc, experienceYears, experienceStartDate, experienceDetails,
                currentLocation, expectedLocations);
    }
}
