package com.globlue.nexacarbon.mrv.domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Value object representing a unique carbon credit identifier.
 *
 * Format: ASSET_ID-YEAR-SEQUENCE
 * Example: SOLAR-001-2024-0001
 *
 * Immutable and can be used in collections.
 */
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class CreditId {
    private final String value;

    public static CreditId of(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("CreditId value cannot be null or empty");
        }
        return new CreditId(value.trim());
    }

    @Override
    public String toString() {
        return value;
    }
}
