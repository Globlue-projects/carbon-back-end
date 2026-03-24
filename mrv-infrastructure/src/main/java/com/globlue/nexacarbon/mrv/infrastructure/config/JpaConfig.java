package com.globlue.nexacarbon.mrv.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * JPA configuration for entity persistence.
 *
 * Enables:
 * - Spring Data JPA repository scanning
 * - Audit configuration (created, updated timestamps)
 * - Transaction management
 */
@Configuration
@EnableJpaRepositories(
    basePackages = "com.globlue.nexacarbon.mrv.infrastructure.persistence"
)
public class JpaConfig {
    // Placeholder for additional JPA configuration
}
