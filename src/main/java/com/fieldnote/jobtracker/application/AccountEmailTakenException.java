package com.fieldnote.jobtracker.application;

public final class AccountEmailTakenException extends RuntimeException {
    public AccountEmailTakenException() { super("An account already exists for this email."); }
}
