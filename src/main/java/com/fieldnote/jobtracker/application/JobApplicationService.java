package com.fieldnote.jobtracker.application;

import com.fieldnote.jobtracker.domain.model.ApplicationPage;
import com.fieldnote.jobtracker.domain.model.ApplicationSummary;
import com.fieldnote.jobtracker.domain.model.ApplicationStatus;
import com.fieldnote.jobtracker.domain.model.JobApplication;
import com.fieldnote.jobtracker.domain.model.JobApplicationDraft;
import com.fieldnote.jobtracker.domain.port.JobApplicationStore;
import java.util.UUID;

public class JobApplicationService {
    private final JobApplicationStore store;

    public JobApplicationService(JobApplicationStore store) {
        this.store = store;
    }

    public ApplicationSummary summary(UUID ownerId) { return store.summaryForOwner(ownerId); }

    public ApplicationPage list(UUID ownerId, ApplicationStatus status, String search, int page, int size) {
        return store.findForOwner(ownerId, status, search, page, size);
    }

    public JobApplication get(UUID ownerId, UUID id) {
        return store.findForOwnerById(ownerId, id).orElseThrow(JobApplicationNotFoundException::new);
    }

    public JobApplication create(UUID ownerId, JobApplicationDraft draft) {
        return store.create(ownerId, draft);
    }

    public JobApplication update(UUID ownerId, UUID id, long expectedVersion, JobApplicationDraft draft) {
        return store.update(ownerId, id, expectedVersion, draft).orElseThrow(JobApplicationNotFoundException::new);
    }

    public void delete(UUID ownerId, UUID id) {
        if (!store.delete(ownerId, id)) {
            throw new JobApplicationNotFoundException();
        }
    }

}
