package com.globlue.nexacarbon.mrv.infrastructure.config;

import org.springframework.context.annotation.Configuration;

/**
 * AWS S3 configuration for IoT data archival.
 *
 * S3 bucket configured with:
 * - WORM (Write-Once-Read-Many) locking
 * - Immutable object archival
 * - Server-side encryption
 * - Versioning enabled
 * - Lifecycle policies for data retention
 */
@Configuration
public class S3Config {
    // Placeholder for S3 bean definitions
    // Will be implemented with actual S3 client configuration
}
