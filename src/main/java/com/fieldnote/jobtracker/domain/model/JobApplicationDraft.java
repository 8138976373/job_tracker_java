package com.fieldnote.jobtracker.domain.model;

import java.time.LocalDate;

public record JobApplicationDraft(
        LocalDate dateApplied,
        String position,
        String company,
        String location,
        String experience,
        String portal,
        String jobLink,
        ApplicationStatus status,
        String notes) {
}
