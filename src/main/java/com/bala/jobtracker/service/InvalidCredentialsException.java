package com.bala.jobtracker.service;

public final class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() { super("Email or password is incorrect."); }
}
