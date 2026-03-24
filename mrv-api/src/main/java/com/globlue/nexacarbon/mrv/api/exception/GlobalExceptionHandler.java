package com.globlue.nexacarbon.mrv.api.exception;

import com.globlue.nexacarbon.mrv.domain.exception.MrvDomainException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.UUID;

/**
 * Global exception handler for REST API.
 *
 * Converts domain exceptions to HTTP responses.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle domain exceptions.
     */
    @ExceptionHandler(MrvDomainException.class)
    public ResponseEntity<ErrorResponse> handleDomainException(MrvDomainException ex) {
        log.warn("Domain exception: {}", ex.getMessage());

        ErrorResponse error = ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .timestamp(Instant.now())
            .status(HttpStatus.BAD_REQUEST.value())
            .error("MrvDomainException")
            .message(ex.getMessage())
            .build();

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle illegal argument exceptions.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        log.warn("Invalid argument: {}", ex.getMessage());

        ErrorResponse error = ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .timestamp(Instant.now())
            .status(HttpStatus.BAD_REQUEST.value())
            .error("IllegalArgumentException")
            .message(ex.getMessage())
            .build();

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle unexpected exceptions.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex) {
        log.error("Unexpected exception", ex);

        ErrorResponse error = ErrorResponse.builder()
            .id(UUID.randomUUID().toString())
            .timestamp(Instant.now())
            .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
            .error("InternalServerError")
            .message("An unexpected error occurred")
            .build();

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(error);
    }
}
