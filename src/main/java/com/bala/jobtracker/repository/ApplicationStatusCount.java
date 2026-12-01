package com.bala.jobtracker.repository;

import com.bala.jobtracker.model.ApplicationStatus;

public record ApplicationStatusCount(ApplicationStatus status, long count) {
}
