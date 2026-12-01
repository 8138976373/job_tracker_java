package com.bala.jobtracker.repository.jobapplication;

import com.bala.jobtracker.model.jobapplication.ApplicationStatus;

public record ApplicationStatusCount(ApplicationStatus status, long count) {
}
