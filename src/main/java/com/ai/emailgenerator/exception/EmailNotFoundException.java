package com.ai.emailgenerator.exception;

public class EmailNotFoundException extends RuntimeException {
    public EmailNotFoundException(Long id) {
        super("Email history not found with id: " + id);
    }

}
