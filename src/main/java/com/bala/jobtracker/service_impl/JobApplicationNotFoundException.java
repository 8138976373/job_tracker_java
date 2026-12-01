package com.bala.jobtracker.service_impl;

public final class JobApplicationNotFoundException extends RuntimeException {
    public JobApplicationNotFoundException() { super("Job application was not found."); }
}
