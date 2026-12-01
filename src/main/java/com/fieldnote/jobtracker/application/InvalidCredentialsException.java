package com.fieldnote.jobtracker.application;

public final class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() { super("Email or password is incorrect."); }
}
