package com.globlue.nexacarbon.mrv.domain.enums;

/**
 * Enumeration of credit lifecycle states.
 *
 * State machine:
 * EMITIDO → CUSTODIADO → LISTADO → RESERVADO → VENDIDO → APOSENTADO
 * Any state → CANCELADO (cancellation)
 */
public enum CreditState {
    /**
     * Credit generated after verification.
     */
    EMITIDO,

    /**
     * Credit held in custody.
     */
    CUSTODIADO,

    /**
     * Credit listed on marketplace.
     */
    LISTADO,

    /**
     * Credit reserved by buyer, pending transaction.
     */
    RESERVADO,

    /**
     * Credit sold/transferred to buyer.
     */
    VENDIDO,

    /**
     * Credit retired from circulation.
     */
    APOSENTADO,

    /**
     * Credit cancelled (invalid, fraudulent, etc).
     */
    CANCELADO
}
