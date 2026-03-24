package com.globlue.nexacarbon.mrv.infrastructure.config;

import org.springframework.context.annotation.Configuration;

/**
 * Kafka configuration for event messaging.
 *
 * Topics:
 * - mrv.data.raw: Raw IoT sensor data ingestion
 * - mrv.emissions.calculated: Calculated emissions results
 * - mrv.report.submitted: MRV reports submitted for verification
 * - mrv.report.verified: Verified reports with issued credits
 * - mrv.alert.data_failure: Data integrity failures
 */
@Configuration
public class KafkaConfig {
    // Topic names as constants
    public static final String TOPIC_RAW_DATA = "mrv.data.raw";
    public static final String TOPIC_EMISSIONS_CALCULATED = "mrv.emissions.calculated";
    public static final String TOPIC_REPORT_SUBMITTED = "mrv.report.submitted";
    public static final String TOPIC_REPORT_VERIFIED = "mrv.report.verified";
    public static final String TOPIC_ALERT_DATA_FAILURE = "mrv.alert.data_failure";

    // Placeholder for producer and consumer bean definitions
    // Will be implemented with actual Kafka configuration
}
