package com.globlue.nexacarbon.mrv.common.constant;

/**
 * Application-wide constants.
 */
public final class MrvConstants {

    private MrvConstants() {
        // Constants class, no instantiation
    }

    // Kafka Topics
    public static final String KAFKA_TOPIC_RAW_DATA = "mrv.data.raw";
    public static final String KAFKA_TOPIC_EMISSIONS_CALCULATED = "mrv.emissions.calculated";
    public static final String KAFKA_TOPIC_REPORT_SUBMITTED = "mrv.report.submitted";
    public static final String KAFKA_TOPIC_REPORT_VERIFIED = "mrv.report.verified";
    public static final String KAFKA_TOPIC_ALERT_DATA_FAILURE = "mrv.alert.data_failure";

    // S3 Bucket and Paths
    public static final String S3_BUCKET_NAME = "nexa-carbon-iot-archive";
    public static final String S3_IOT_DATA_PREFIX = "iot-data/";
    public static final String S3_REPORTS_PREFIX = "reports/";

    // Data Collection Intervals
    public static final long IOT_COLLECTION_INTERVAL_MS = 15 * 60 * 1000; // 15 minutes
    public static final long IOT_COLLECTION_INTERVAL_SECONDS = 900; // 15 minutes

    // Report Period Constraints
    public static final long MIN_REPORT_PERIOD_MS = 30L * 24 * 60 * 60 * 1000; // 30 days
    public static final long MAX_REPORT_PERIOD_MS = 365L * 24 * 60 * 60 * 1000; // 1 year

    // Credit Constants
    public static final long CREDITS_PER_TONNE_CO2E = 1; // 1 credit = 1 tonne CO2e

    // Hash Constants
    public static final int SHA256_HEX_LENGTH = 64;

    // Security Roles
    public static final String ROLE_GERADOR = "GERADOR";
    public static final String ROLE_VVB = "VVB";
    public static final String ROLE_COMPRADOR = "COMPRADOR";
    public static final String ROLE_ADMIN = "ADMIN";

    // Pagination
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;

    // Validation Messages
    public static final String ERROR_INVALID_ASSET_ID = "Invalid asset ID format";
    public static final String ERROR_INVALID_CREDIT_ID = "Invalid credit ID format";
    public static final String ERROR_INVALID_REPORT_ID = "Invalid report ID format";
    public static final String ERROR_ASSET_NOT_FOUND = "Asset not found";
    public static final String ERROR_CREDIT_NOT_FOUND = "Credit not found";
    public static final String ERROR_REPORT_NOT_FOUND = "Report not found";
    public static final String ERROR_DATA_INTEGRITY_FAILED = "Data integrity validation failed";
    public static final String ERROR_INVALID_STATE_TRANSITION = "Invalid state transition";
}
