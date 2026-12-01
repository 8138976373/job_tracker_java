package com.bala.jobtracker.service;

public final class StaleApplicationException extends RuntimeException {
    public StaleApplicationException() { super("This application changed elsewhere. Refresh and try again."); }
}
