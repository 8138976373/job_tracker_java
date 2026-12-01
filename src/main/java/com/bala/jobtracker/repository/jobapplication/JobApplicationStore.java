package com.bala.jobtracker.repository.jobapplication;

import com.bala.jobtracker.model.jobapplication.ApplicationPage;
import com.bala.jobtracker.model.jobapplication.ApplicationSummary;
import com.bala.jobtracker.model.jobapplication.ApplicationStatus;
import com.bala.jobtracker.model.jobapplication.JobApplication;
import com.bala.jobtracker.model.jobapplication.JobApplicationDraft;
import java.util.Optional;
import java.util.UUID;

public interface JobApplicationStore {
    ApplicationSummary summaryForOwner(UUID ownerId);
    ApplicationPage findForOwner(UUID ownerId, ApplicationStatus status, String search, int page, int size);
    Optional<JobApplication> findForOwnerById(UUID ownerId, UUID applicationId);
    JobApplication create(UUID ownerId, JobApplicationDraft draft);
    Optional<JobApplication> update(UUID ownerId, UUID applicationId, long expectedVersion, JobApplicationDraft draft);
    boolean delete(UUID ownerId, UUID applicationId);
}
