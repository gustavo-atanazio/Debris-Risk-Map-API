package com.debris_risk_map_api.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity @Table(name = "simulation_states") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class SimulationState {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Instant currentSimulationTime;
  private Double speedMultiplier;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "selected_scenario_id")
  private Scenario selectedScenario;

  @Column(nullable = false)
  @Builder.Default
  private Boolean heatmapEnabled = false;

  @Column(nullable = false)
  @Builder.Default
  private Boolean orbitalLinesEnabled = true;

  @Column(nullable = false)
  @Builder.Default
  private Boolean satelliteVisibility = true;

  @Column(nullable = false)
  @Builder.Default
  private Boolean debrisVisibility = true;

  @Column(nullable = false)
  private Instant updatedAt;

  @PrePersist
  protected void onCreate() { updatedAt = Instant.now(); }

  @PreUpdate
  protected void onUpdate() { updatedAt = Instant.now(); }
}