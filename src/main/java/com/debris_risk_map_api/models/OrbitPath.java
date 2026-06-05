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
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.debris_risk_map_api.models.enums.ObjectType;
import com.debris_risk_map_api.models.enums.OrbitType;

@Entity @Table(name = "orbit_paths") @Data
@NoArgsConstructor @AllArgsConstructor @Builder
public class OrbitPath {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private ObjectType objectType;

  @Column(nullable = false)
  private Long objectId;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private OrbitType orbitType;

  private Double semiMajorAxis;
  private Double eccentricity;
  private Double inclination;
  private Double periodSeconds;
  private Double currentAngle;
  private Double animationSpeed;

  @Column(nullable = false, updatable = false)
  private Instant createdAt;

  @PrePersist
  protected void onCreate() { createdAt = Instant.now(); }
}