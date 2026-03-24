package com.globlue.nexacarbon.mrv;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Spring Boot application for Nexa Carbon MRV Engine.
 *
 * Monitoring, Reporting & Verification system for carbon credit platform.
 */
@SpringBootApplication(scanBasePackages = {
    "com.globlue.nexacarbon.mrv"
})
@EnableScheduling
public class MrvApplication {

    public static void main(String[] args) {
        SpringApplication.run(MrvApplication.class, args);
    }
}
