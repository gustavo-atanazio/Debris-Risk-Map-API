package com.debris_risk_map_api.DTO.Simulation;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SimulationAdvanceRequestDTO(
  @NotNull(message = "O campo 'hours' é obrigatório")
  @Min(value = 1, message = "O valor mínimo para 'hours' é 1")
  Integer hours
) {}