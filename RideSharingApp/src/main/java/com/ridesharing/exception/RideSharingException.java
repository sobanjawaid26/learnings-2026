package com.ridesharing.exception;

/**
 * Base exception for ride sharing application.
 * Interview Tip: Shows proper exception hierarchy.
 */
public class RideSharingException extends RuntimeException {
    private String errorCode;

    public RideSharingException(String message) {
        super(message);
    }

    public RideSharingException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public RideSharingException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getErrorCode() {
        return errorCode;
    }
}
