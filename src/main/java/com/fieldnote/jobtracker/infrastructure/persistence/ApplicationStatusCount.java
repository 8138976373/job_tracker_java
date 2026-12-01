package com.fieldnote.jobtracker.infrastructure.persistence;

import com.fieldnote.jobtracker.domain.model.ApplicationStatus;

public record ApplicationStatusCount(ApplicationStatus status, long count) {
}
