package com.ai.emailgenerator.exception;

import org.springframework.http.HttpStatusCode;

public class AiServiceException extends RuntimeException {

    private final HttpStatusCode statusCode;

    public AiServiceException(String message, HttpStatusCode statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public HttpStatusCode getStatusCode() {
        return statusCode;
    }
}