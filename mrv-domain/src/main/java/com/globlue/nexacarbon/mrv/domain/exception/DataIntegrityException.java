package com.globlue.nexacarbon.mrv.domain.exception;

/**
 * Thrown when IoT data fails integrity validation (hash mismatch, corrupt data, etc).
 */
public class DataIntegrityException extends MrvDomainException {

    public DataIntegrityException(String message) {
        super(message);
    }

    public DataIntegrityException(String message, Throwable cause) {
        super(message, cause);
    }
}
