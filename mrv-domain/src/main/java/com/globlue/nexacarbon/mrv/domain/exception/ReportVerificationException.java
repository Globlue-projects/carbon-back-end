package com.globlue.nexacarbon.mrv.domain.exception;

/**
 * Thrown when MRV report verification fails.
 */
public class ReportVerificationException extends MrvDomainException {

    public ReportVerificationException(String message) {
        super(message);
    }

    public ReportVerificationException(String message, Throwable cause) {
        super(message, cause);
    }
}
