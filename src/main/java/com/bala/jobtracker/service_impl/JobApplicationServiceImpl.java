package com.bala.jobtracker.service_impl;

import com.bala.jobtracker.service.JobApplicationNotFoundException;
import com.bala.jobtracker.service.JobApplicationService;
import com.bala.jobtracker.model.jobapplication.ApplicationPage;
import com.bala.jobtracker.model.jobapplication.ApplicationSummary;
import com.bala.jobtracker.model.jobapplication.ApplicationStatus;
import com.bala.jobtracker.model.jobapplication.JobApplication;
import com.bala.jobtracker.model.jobapplication.JobApplicationDraft;
import com.bala.jobtracker.repository.jobapplication.JobApplicationStore;
import java.util.UUID;

public class JobApplicationServiceImpl implements JobApplicationService {
    private final JobApplicationStore store;

    public JobApplicationServiceImpl(JobApplicationStore store) {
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
