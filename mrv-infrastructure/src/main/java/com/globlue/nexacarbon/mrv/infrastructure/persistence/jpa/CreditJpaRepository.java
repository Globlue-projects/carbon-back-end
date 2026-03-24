package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Spring Data JPA repository for Credit entities.
 */
@Repository
public interface CreditJpaRepository extends JpaRepository<CreditJpaEntity, UUID> {

    Optional<CreditJpaEntity> findByCreditCode(String creditCode);
}
