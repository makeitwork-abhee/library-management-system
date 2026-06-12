package com.dexterBlaze.LMS.exception;

public class MaximumBookLimitExceededException extends RuntimeException {
    public MaximumBookLimitExceededException(String message) {
        super(message);
    }
}
