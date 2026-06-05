package com.debris_risk_map_api.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.debris_risk_map_api.models.OrbitPath;
import com.debris_risk_map_api.models.enums.ObjectType;

public interface OrbitPathRepository extends JpaRepository<OrbitPath, Long> {
  Optional<OrbitPath> findByObjectTypeAndObjectId(ObjectType objectType, Long objectId);
}