package com.globlue.nexacarbon.mrv.application.port.out;

import java.util.Optional;
import java.util.UUID;

/**
 * Output port (repository) for MRV report persistence.
 *
 * Adapter implementations will provide JPA, MongoDB, etc.
 */
public interface MrvReportRepository {

    /**
     * Find an MRV report by ID.
     *
     * @param reportId the report identifier
     * @return the report if found
     */
    Optional<Object> findById(UUID reportId);

    /**
     * Save or update an MRV report.
     *
     * @param report the report to persist
     */
    void save(Object report);

    /**
     * Delete an MRV report.
     *
     * @param reportId the report to delete
     */
    void delete(UUID reportId);
}
