package com.globlue.nexacarbon.mrv.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.UUID;

/**
 * Spring Data JPA repository for Asset entities.
 */
@Repository
public interface AssetJpaRepository extends JpaRepository<AssetJpaEntity, UUID> {

    Optional<AssetJpaEntity> findByAssetCode(String assetCode);
}
