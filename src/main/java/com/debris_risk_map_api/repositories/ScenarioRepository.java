package com.debris_risk_map_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.debris_risk_map_api.models.Scenario;

public interface ScenarioRepository extends JpaRepository<Scenario, Long> {}