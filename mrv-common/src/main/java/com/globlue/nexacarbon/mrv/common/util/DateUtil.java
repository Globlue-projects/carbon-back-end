package com.globlue.nexacarbon.mrv.common.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility for date/time operations.
 *
 * Used for:
 * - Converting between Unix timestamps and human-readable dates
 * - Report period calculations
 * - Timezone handling
 */
public final class DateUtil {

    private DateUtil() {
        // Utility class, no instantiation
    }

    private static final ZoneId UTC = ZoneId.of("UTC");
    private static final DateTimeFormatter ISO_8601 = DateTimeFormatter.ISO_INSTANT;

    /**
     * Convert Unix timestamp (milliseconds) to Instant.
     *
     * @param timestampMs Unix timestamp in milliseconds
     * @return Instant
     */
    public static Instant fromMillis(long timestampMs) {
        return Instant.ofEpochMilli(timestampMs);
    }

    /**
     * Convert Unix timestamp (seconds) to Instant.
     *
     * @param timestampSecs Unix timestamp in seconds
     * @return Instant
     */
    public static Instant fromSeconds(long timestampSecs) {
        return Instant.ofEpochSecond(timestampSecs);
    }

    /**
     * Convert Instant to Unix timestamp in milliseconds.
     *
     * @param instant the instant
     * @return Unix timestamp in milliseconds
     */
    public static long toMillis(Instant instant) {
        return instant.toEpochMilli();
    }

    /**
     * Convert Instant to Unix timestamp in seconds.
     *
     * @param instant the instant
     * @return Unix timestamp in seconds
     */
    public static long toSeconds(Instant instant) {
        return instant.getEpochSecond();
    }

    /**
     * Format Instant as ISO-8601 string.
     *
     * @param instant the instant
     * @return ISO-8601 formatted string
     */
    public static String formatISO8601(Instant instant) {
        return ISO_8601.format(instant);
    }

    /**
     * Get current time as Instant.
     *
     * @return current instant
     */
    public static Instant now() {
        return Instant.now();
    }

    /**
     * Get current time as Unix timestamp in milliseconds.
     *
     * @return current timestamp in milliseconds
     */
    public static long nowMillis() {
        return System.currentTimeMillis();
    }

    /**
     * Get current time as Unix timestamp in seconds.
     *
     * @return current timestamp in seconds
     */
    public static long nowSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    /**
     * Convert Instant to LocalDateTime in UTC.
     *
     * @param instant the instant
     * @return LocalDateTime in UTC
     */
    public static LocalDateTime toLocalDateTimeUTC(Instant instant) {
        return instant.atZone(UTC).toLocalDateTime();
    }

    /**
     * Convert Instant to LocalDateTime in specified timezone.
     *
     * @param instant the instant
     * @param zoneId the timezone
     * @return LocalDateTime in specified timezone
     */
    public static LocalDateTime toLocalDateTime(Instant instant, ZoneId zoneId) {
        return instant.atZone(zoneId).toLocalDateTime();
    }

    /**
     * Convert LocalDateTime (UTC) to Instant.
     *
     * @param localDateTime the local date time
     * @return Instant
     */
    public static Instant fromLocalDateTimeUTC(LocalDateTime localDateTime) {
        return ZonedDateTime.of(localDateTime, UTC).toInstant();
    }
}
