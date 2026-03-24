package com.globlue.nexacarbon.mrv.security.annotation;

import org.springframework.security.access.prepost.PreAuthorize;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation requiring ROLE_GERADOR (plant operator) access.
 *
 * Applied to methods that only operators can call.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@PreAuthorize("hasRole('GERADOR')")
public @interface RequireGerador {
}
