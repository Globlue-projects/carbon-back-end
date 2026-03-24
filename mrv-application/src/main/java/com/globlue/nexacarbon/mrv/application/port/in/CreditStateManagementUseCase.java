package com.globlue.nexacarbon.mrv.application.port.in;

/**
 * Input port (use case) for managing credit lifecycle state transitions.
 *
 * Responsible for:
 * - Validating state transitions (EMITIDO → CUSTODIADO → LISTADO → RESERVADO → VENDIDO → APOSENTADO)
 * - Handling credit cancellation
 * - Publishing state change events
 * - Enforcing business rules
 */
public interface CreditStateManagementUseCase {
    // Placeholder for use case definition
    // Will be implemented in concrete use cases
}
