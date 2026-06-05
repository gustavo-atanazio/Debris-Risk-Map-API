package com.debris_risk_map_api.services;

import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.debris_risk_map_api.DTO.Scenario.ScenarioResponseDTO;
import com.debris_risk_map_api.exceptions.ResourceNotFoundException;
import com.debris_risk_map_api.models.Scenario;
import com.debris_risk_map_api.repositories.ScenarioRepository;
import com.debris_risk_map_api.repositories.SimulationStateRepository;

@Service
@RequiredArgsConstructor
public class ScenarioService {
  private final ScenarioRepository scenarioRepository;
  private final SimulationStateRepository simulationStateRepository;

  @Transactional(readOnly = true)
  public List<ScenarioResponseDTO> findAll() {
    return scenarioRepository.findAll().stream()
      .map(ScenarioResponseDTO::from)
      .toList()
    ;
  }

  @Transactional
  public ScenarioResponseDTO apply(Long id) {
    Scenario target = scenarioRepository.findById(id)
      .orElseThrow(() -> new ResourceNotFoundException("Scenario", id))
    ;

    // Deactivate all scenarios
    List<Scenario> all = scenarioRepository.findAll();

    all.forEach(s -> s.setActive(false));
    scenarioRepository.saveAll(all);

    // Activate the target scenario
    target.setActive(true);
    scenarioRepository.save(target);

    // Update SimulationState
    simulationStateRepository.findAll().stream().findFirst().ifPresent(state -> {
      state.setSelectedScenario(target);
      simulationStateRepository.save(state);
    });

    return ScenarioResponseDTO.from(target);
  }

  @Transactional
  public void reset() {
    List<Scenario> all = scenarioRepository.findAll();

    all.forEach(s -> s.setActive(false));
    scenarioRepository.saveAll(all);

    simulationStateRepository.findAll().stream().findFirst().ifPresent(state -> {
      state.setSelectedScenario(null);
      simulationStateRepository.save(state);
    });
  }
}