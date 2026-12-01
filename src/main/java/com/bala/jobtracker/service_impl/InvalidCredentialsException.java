package com.bala.jobtracker.service_impl;

public final class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() { super("Email or password is incorrect."); }
}
