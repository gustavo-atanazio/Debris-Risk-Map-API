package com.debris_risk_map_api.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.debris_risk_map_api.models.enums.RiskLevel;
import com.debris_risk_map_api.models.enums.SatelliteStatus;

@Entity @Table(name = "satellites") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class Satellite {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false, unique = true)
  private String code;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private SatelliteStatus status;

  private Double altitudeKm;
  private Double velocityKmh;
  private Double inclinationDeg;
  private Double orbitalRadius;
  private Double orbitalAngle;
  private Double latitude;
  private Double longitude;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private RiskLevel riskLevel;

  private String operator;
  private Instant launchedAt;

  @Column(columnDefinition = "TEXT")
  private String description;

  private String color;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;

  @Column(nullable = false)
  private Instant updatedAt;

  @PrePersist
  protected void onCreate() {
    createdAt = Instant.now();
    updatedAt = Instant.now();
  }

  @PreUpdate
  protected void onUpdate() { updatedAt = Instant.now(); }
}