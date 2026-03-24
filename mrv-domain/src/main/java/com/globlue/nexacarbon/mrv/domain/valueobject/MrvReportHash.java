package com.globlue.nexacarbon.mrv.domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Value object representing a SHA-256 hash of an MRV report.
 *
 * Used for data integrity verification and blockchain auditing.
 * Always 64 character hexadecimal string (SHA-256 output).
 *
 * Immutable.
 */
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class MrvReportHash {
    private final String value;

    private static final int SHA256_HEX_LENGTH = 64;

    public static MrvReportHash of(String hexValue) {
        if (hexValue == null || hexValue.length() != SHA256_HEX_LENGTH) {
            throw new IllegalArgumentException(
                "MrvReportHash must be a 64-character SHA-256 hex string"
            );
        }
        return new MrvReportHash(hexValue.toLowerCase());
    }

    @Override
    public String toString() {
        return value;
    }
}
