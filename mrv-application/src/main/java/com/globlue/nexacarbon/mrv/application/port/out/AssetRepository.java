package com.globlue.nexacarbon.mrv.application.port.out;

import com.globlue.nexacarbon.mrv.domain.valueobject.AssetId;

import java.util.Optional;

/**
 * Output port (repository) for asset persistence.
 *
 * Adapter implementations will provide JPA, MongoDB, etc.
 */
public interface AssetRepository {

    /**
     * Find an asset by ID.
     *
     * @param assetId the asset identifier
     * @return the asset if found
     */
    Optional<Object> findById(AssetId assetId);

    /**
     * Save or update an asset.
     *
     * @param asset the asset to persist
     */
    void save(Object asset);

    /**
     * Delete an asset.
     *
     * @param assetId the asset to delete
     */
    void delete(AssetId assetId);
}
