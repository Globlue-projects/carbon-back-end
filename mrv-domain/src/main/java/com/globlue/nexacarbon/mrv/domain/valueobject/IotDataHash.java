package com.globlue.nexacarbon.mrv.domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Value object representing a SHA-256 hash of IoT sensor data.
 *
 * All IoT data collected from plants is hashed on ingestion for tamper-proof archival.
 * Always 64 character hexadecimal string (SHA-256 output).
 *
 * Immutable.
 */
@Getter
@EqualsAndHashCode
@RequiredArgsConstructor
public class IotDataHash {
    private final String value;

    private static final int SHA256_HEX_LENGTH = 64;

    public static IotDataHash of(String hexValue) {
        if (hexValue == null || hexValue.length() != SHA256_HEX_LENGTH) {
            throw new IllegalArgumentException(
                "IotDataHash must be a 64-character SHA-256 hex string"
            );
        }
        return new IotDataHash(hexValue.toLowerCase());
    }

    @Override
    public String toString() {
        return value;
    }
}
