package com.globlue.nexacarbon.mrv.domain.exception;

/**
 * Base exception for all MRV domain layer errors.
 * Represents failures in core business logic or invariant violations.
 */
public class MrvDomainException extends RuntimeException {

    public MrvDomainException(String message) {
        super(message);
    }

    public MrvDomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
