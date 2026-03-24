package com.globlue.nexacarbon.mrv.domain.enums;

/**
 * Carbon accounting methodologies supported by the MRV Engine.
 *
 * ACM0002: For solar and wind projects.
 * AMS-III.D: For thermal energy substitution (diesel plants).
 */
public enum Methodology {
    /**
     * Consolidated methodology for solar and wind renewable energy generation.
     */
    ACM0002("Solar/Wind"),

    /**
     * Methodology for thermal energy substitution with solar heating.
     * Used for diesel plant displacement.
     */
    AMS_III_D("Diesel/Thermal");

    private final String description;

    Methodology(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
