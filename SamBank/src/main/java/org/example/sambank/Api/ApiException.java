package org.example.sambank.Api;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}
