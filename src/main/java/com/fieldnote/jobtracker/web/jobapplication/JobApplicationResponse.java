package com.fieldnote.jobtracker.web.jobapplication;

import com.fieldnote.jobtracker.domain.model.ApplicationStatus;
import com.fieldnote.jobtracker.domain.model.JobApplication;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record JobApplicationResponse(
        UUID id, LocalDate dateApplied, String position, String company, String location,
        String experience, String portal, String jobLink, ApplicationStatus status,
        String notes, Instant createdAt, Instant updatedAt, long version) {
    static JobApplicationResponse from(JobApplication item) {
        return new JobApplicationResponse(item.id(), item.dateApplied(), item.position(), item.company(), item.location(),
                item.experience(), item.portal(), item.jobLink(), item.status(), item.notes(), item.createdAt(), item.updatedAt(), item.version());
    }
}
