package com.globlue.nexacarbon.mrv.common.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility for computing SHA-256 hashes for data integrity verification.
 *
 * Used for:
 * - IoT data ingestion hashing
 * - MRV report hashing
 * - Blockchain audit trail
 */
public final class HashUtil {

    private HashUtil() {
        // Utility class, no instantiation
    }

    /**
     * Compute SHA-256 hash of a byte array.
     *
     * @param data the data to hash
     * @return SHA-256 hash as 64-character hexadecimal string
     * @throws IllegalStateException if SHA-256 is not available
     */
    public static String sha256(byte[] data) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data);
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }

    /**
     * Compute SHA-256 hash of a string.
     *
     * @param data the string to hash
     * @return SHA-256 hash as 64-character hexadecimal string
     */
    public static String sha256(String data) {
        return sha256(data.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Convert byte array to hexadecimal string.
     *
     * @param bytes the byte array
     * @return hexadecimal representation
     */
    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    /**
     * Verify a hash against computed hash.
     *
     * @param data the data to verify
     * @param expectedHash the expected hash
     * @return true if hashes match, false otherwise
     */
    public static boolean verify(byte[] data, String expectedHash) {
        String computed = sha256(data);
        return computed.equalsIgnoreCase(expectedHash);
    }

    /**
     * Verify a string hash against computed hash.
     *
     * @param data the string to verify
     * @param expectedHash the expected hash
     * @return true if hashes match, false otherwise
     */
    public static boolean verify(String data, String expectedHash) {
        return verify(data.getBytes(StandardCharsets.UTF_8), expectedHash);
    }
}
