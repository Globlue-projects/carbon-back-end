package com.globlue.nexacarbon.mrv.domain.exception;

/**
 * Thrown when attempting an invalid state transition in the credit lifecycle.
 * E.g., trying to move from LISTADO directly to VENDIDO without RESERVADO.
 */
public class InvalidCreditStateTransitionException extends MrvDomainException {

    public InvalidCreditStateTransitionException(String from, String to) {
        super("Invalid credit state transition: " + from + " -> " + to);
    }
}
