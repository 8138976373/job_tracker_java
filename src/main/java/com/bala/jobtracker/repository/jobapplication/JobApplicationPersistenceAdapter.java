package com.bala.jobtracker.repository.jobapplication;

import com.bala.jobtracker.entities.JobApplicationEntity;
import com.bala.jobtracker.model.jobapplication.ApplicationPage;
import com.bala.jobtracker.model.jobapplication.ApplicationSummary;
import com.bala.jobtracker.model.jobapplication.ApplicationStatus;
import com.bala.jobtracker.model.jobapplication.JobApplication;
import com.bala.jobtracker.model.jobapplication.JobApplicationDraft;
import com.bala.jobtracker.service.StaleApplicationException;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Locale;
import java.util.UUID;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(readOnly = true)
public class JobApplicationPersistenceAdapter implements JobApplicationStore {
    private final SpringJobApplicationRepository repository;
    private final Clock clock;

    public JobApplicationPersistenceAdapter(SpringJobApplicationRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Override
    public ApplicationSummary summaryForOwner(UUID ownerId) {
        var counts = repository.countsByStatus(ownerId).stream().collect(java.util.stream.Collectors.toMap(ApplicationStatusCount::status, ApplicationStatusCount::count));
        long interviews = counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.INTERVIEW, 0L);
        long active = counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.SAVED, 0L)
                + counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.APPLIED, 0L)
                + counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.ASSESSMENT, 0L)
                + interviews;
        return new ApplicationSummary(repository.countByOwnerId(ownerId), active, interviews,
                counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.OFFER, 0L),
                counts.getOrDefault(com.bala.jobtracker.model.jobapplication.ApplicationStatus.REJECTED, 0L));
    }

    @Override
    public ApplicationPage findForOwner(UUID ownerId, ApplicationStatus status, String search, int page, int size) {
        Specification<JobApplicationEntity> criteria = (root, query, builder) -> {
            var predicates = new ArrayList<jakarta.persistence.criteria.Predicate>();
            predicates.add(builder.equal(root.get("ownerId"), ownerId));
            if (status != null) predicates.add(builder.equal(root.get("status"), status));
            if (search != null && !search.isBlank()) {
                var contains = "%" + search.trim().toLowerCase(Locale.ROOT) + "%";
                predicates.add(builder.or(
                        builder.like(builder.lower(root.get("position")), contains),
                        builder.like(builder.lower(root.get("company")), contains),
                        builder.like(builder.lower(root.get("location")), contains),
                        builder.like(builder.lower(root.get("portal")), contains)));
            }
            return builder.and(predicates.toArray(jakarta.persistence.criteria.Predicate[]::new));
        };
        var ordering = Sort.by(Sort.Order.desc("dateApplied").nullsLast(), Sort.Order.desc("createdAt"));
        var result = repository.findAll(criteria, PageRequest.of(page, size, ordering));
        return new ApplicationPage(result.getContent().stream().map(JobApplicationEntity::toDomain).toList(), page, size, result.getTotalElements(), result.getTotalPages());
    }

    @Override
    public Optional<JobApplication> findForOwnerById(UUID ownerId, UUID applicationId) {
        return repository.findById(applicationId).filter(entity -> entity.ownerId().equals(ownerId)).map(JobApplicationEntity::toDomain);
    }

    @Override
    @Transactional
    public JobApplication create(UUID ownerId, JobApplicationDraft draft) {
        return repository.saveAndFlush(JobApplicationEntity.create(ownerId, draft, clock.instant())).toDomain();
    }

    @Override
    @Transactional
    public Optional<JobApplication> update(UUID ownerId, UUID applicationId, long expectedVersion, JobApplicationDraft draft) {
        var entity = repository.findById(applicationId).filter(candidate -> candidate.ownerId().equals(ownerId));
        if (entity.isEmpty()) return Optional.empty();
        var current = entity.get();
        if (current.version() != expectedVersion) throw new StaleApplicationException();
        current.apply(draft);
        current.setUpdatedAt(clock.instant());
        return Optional.of(repository.saveAndFlush(current).toDomain());
    }

    @Override
    @Transactional
    public boolean delete(UUID ownerId, UUID applicationId) {
        var entity = repository.findById(applicationId).filter(candidate -> candidate.ownerId().equals(ownerId));
        if (entity.isEmpty()) return false;
        repository.delete(entity.get());
        return true;
    }
}
