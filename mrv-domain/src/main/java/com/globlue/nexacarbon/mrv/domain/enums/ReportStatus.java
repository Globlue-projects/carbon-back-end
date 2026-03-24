package com.globlue.nexacarbon.mrv.domain.enums;

/**
 * Status of an MRV (Monitoring, Reporting & Verification) report.
 *
 * Workflow: DRAFT → SUBMITTED → VERIFIED → ACCEPTED → FINALIZED
 *           or
 *           → SUBMITTED → REJECTED → DRAFT (for revision)
 */
public enum ReportStatus {
    /**
     * Report being prepared by plant operator.
     */
    DRAFT,

    /**
     * Report submitted to verifier.
     */
    SUBMITTED,

    /**
     * Report being verified by VVB (Verification and Validation Body).
     */
    VERIFYING,

    /**
     * Report verification successful.
     */
    VERIFIED,

    /**
     * Report accepted and credits issued.
     */
    ACCEPTED,

    /**
     * Report verification rejected, requires revision.
     */
    REJECTED,

    /**
     * Report finalized and published.
     */
    FINALIZED
}
