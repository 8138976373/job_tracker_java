package com.bala.jobtracker.service;

import com.bala.jobtracker.model.jobapplication.ApplicationPage;
import com.bala.jobtracker.model.jobapplication.ApplicationSummary;
import com.bala.jobtracker.model.jobapplication.ApplicationStatus;
import com.bala.jobtracker.model.jobapplication.JobApplication;
import com.bala.jobtracker.model.jobapplication.JobApplicationDraft;
import java.util.UUID;

public interface JobApplicationService {
    ApplicationSummary summary(UUID ownerId);
    ApplicationPage list(UUID ownerId, ApplicationStatus status, String search, int page, int size);
    JobApplication get(UUID ownerId, UUID id);
    JobApplication create(UUID ownerId, JobApplicationDraft draft);
    JobApplication update(UUID ownerId, UUID id, long expectedVersion, JobApplicationDraft draft);
    void delete(UUID ownerId, UUID id);
}
