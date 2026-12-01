package com.bala.jobtracker.model.jobapplication;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record JobApplication(
        UUID id,
        UUID ownerId,
        LocalDate dateApplied,
        String position,
        String company,
        String location,
        String experience,
        String portal,
        String jobLink,
        ApplicationStatus status,
        String notes,
        Instant createdAt,
        Instant updatedAt,
        long version) {
}
