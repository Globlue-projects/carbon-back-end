package com.globlue.nexacarbon.mrv.domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Value object representing a unique asset identifier (solar/wind/diesel plant).
 *
 * Encapsulates the concept of asset identity within the domain.
 * Immutable and can be used in collections.
 */
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class AssetId {
    private final String value;

    public static AssetId of(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("AssetId value cannot be null or empty");
        }
        return new AssetId(value.trim());
    }

    @Override
    public String toString() {
        return value;
    }
}
