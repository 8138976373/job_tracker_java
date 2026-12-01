package com.fieldnote.jobtracker.infrastructure.persistence;

import com.fieldnote.jobtracker.domain.model.ApplicationStatus;
import com.fieldnote.jobtracker.domain.model.JobApplication;
import com.fieldnote.jobtracker.domain.model.JobApplicationDraft;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "job_application")
public class JobApplicationEntity {
    @Id private UUID id;
    @Column(name = "owner_id", nullable = false) private UUID ownerId;
    @Column(name = "date_applied") private LocalDate dateApplied;
    @Column(nullable = false, length = 160) private String position;
    @Column(nullable = false, length = 160) private String company;
    @Column(nullable = false, length = 160) private String location;
    @Column(nullable = false, length = 80) private String experience;
    @Column(nullable = false, length = 80) private String portal;
    @Column(name = "job_link", length = 2048) private String jobLink;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 24) private ApplicationStatus status;
    @Column(nullable = false, length = 2000) private String notes;
    @Column(name = "created_at", nullable = false) private Instant createdAt;
    @Column(name = "updated_at", nullable = false) private Instant updatedAt;
    @Version @Column(nullable = false) private long version;

    protected JobApplicationEntity() { }

    static JobApplicationEntity create(UUID ownerId, JobApplicationDraft draft, Instant now) {
        var entity = new JobApplicationEntity();
        entity.id = UUID.randomUUID();
        entity.ownerId = ownerId;
        entity.createdAt = now;
        entity.updatedAt = now;
        entity.apply(draft);
        return entity;
    }

    void apply(JobApplicationDraft draft) {
        dateApplied = draft.dateApplied();
        position = draft.position().trim();
        company = draft.company().trim();
        location = draft.location().trim();
        experience = draft.experience().trim();
        portal = draft.portal().trim();
        jobLink = draft.jobLink() == null || draft.jobLink().isBlank() ? null : draft.jobLink().trim();
        status = draft.status();
        notes = draft.notes() == null ? "" : draft.notes().trim();
    }

    void setUpdatedAt(Instant value) { updatedAt = value; }

    JobApplication toDomain() {
        return new JobApplication(id, ownerId, dateApplied, position, company, location, experience, portal, jobLink, status, notes, createdAt, updatedAt, version);
    }

    UUID ownerId() { return ownerId; }
    long version() { return version; }
}
