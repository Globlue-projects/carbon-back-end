package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Spring Data JPA repository for IoT Data entities.
 */
@Repository
public interface IotDataJpaRepository extends JpaRepository<IotDataJpaEntity, UUID> {
}
