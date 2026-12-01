package com.fieldnote.jobtracker.domain.port;

import com.fieldnote.jobtracker.domain.model.ApplicationPage;
import com.fieldnote.jobtracker.domain.model.ApplicationSummary;
import com.fieldnote.jobtracker.domain.model.ApplicationStatus;
import com.fieldnote.jobtracker.domain.model.JobApplication;
import com.fieldnote.jobtracker.domain.model.JobApplicationDraft;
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
