package com.debris_risk_map_api.DTO.Analytics;

import java.time.Instant;

import com.debris_risk_map_api.models.AnalyticsData;

public record AnalyticsDataResponseDTO(
  Long id,
  Integer totalSatellites,
  Integer totalDebris,
  Integer activeAlerts,
  Integer criticalAlerts,
  Double averageRisk,
  String highestRiskOrbit,
  Instant updatedAt
) {
  public static AnalyticsDataResponseDTO from(AnalyticsData data) {
    return new AnalyticsDataResponseDTO(
      data.getId(),
      data.getTotalSatellites(),
      data.getTotalDebris(),
      data.getActiveAlerts(),
      data.getCriticalAlerts(),
      data.getAverageRisk(),
      data.getHighestRiskOrbit(),
      data.getUpdatedAt()
    );
  }
}