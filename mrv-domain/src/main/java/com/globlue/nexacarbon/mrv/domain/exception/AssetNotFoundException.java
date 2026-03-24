package com.globlue.nexacarbon.mrv.domain.exception;

/**
 * Thrown when an asset (solar/wind/diesel plant) is not found.
 */
public class AssetNotFoundException extends MrvDomainException {

    public AssetNotFoundException(String assetId) {
        super("Asset not found: " + assetId);
    }
}
