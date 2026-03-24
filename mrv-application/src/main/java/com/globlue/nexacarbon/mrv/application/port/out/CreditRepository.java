package com.globlue.nexacarbon.mrv.application.port.out;

import com.globlue.nexacarbon.mrv.domain.valueobject.CreditId;

import java.util.Optional;

/**
 * Output port (repository) for carbon credit persistence.
 *
 * Adapter implementations will provide JPA, MongoDB, etc.
 */
public interface CreditRepository {

    /**
     * Find a credit by ID.
     *
     * @param creditId the credit identifier
     * @return the credit if found
     */
    Optional<Object> findById(CreditId creditId);

    /**
     * Save or update a credit.
     *
     * @param credit the credit to persist
     */
    void save(Object credit);

    /**
     * Delete a credit.
     *
     * @param creditId the credit to delete
     */
    void delete(CreditId creditId);
}
