package com.arthur.cleanentry.auth.exception;

public class PasswordTooLongException extends RuntimeException {

    public PasswordTooLongException() {
        super("Password exceeds 72 bytes");
    }
}