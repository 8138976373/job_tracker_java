package com.fieldnote.jobtracker.application;

public final class JobApplicationNotFoundException extends RuntimeException {
    public JobApplicationNotFoundException() { super("Job application was not found."); }
}
