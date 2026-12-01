package com.bala.jobtracker.service_impl;

public final class AccountEmailTakenException extends RuntimeException {
    public AccountEmailTakenException() { super("An account already exists for this email."); }
}
