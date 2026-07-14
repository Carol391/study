package com.example.springSercurity.controller;

import com.example.springSercurity.dto.ScenarioStatusResponse;
import com.example.springSercurity.service.ScenarioStatusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/scenarios")
public class ScenarioStatusController {

    private final ScenarioStatusService scenarioStatusService;

    public ScenarioStatusController(ScenarioStatusService scenarioStatusService) {
        this.scenarioStatusService = scenarioStatusService;
    }

    @GetMapping("/{scenarioId}/status")
    public ResponseEntity<ScenarioStatusResponse> getScenarioStatus(@PathVariable String scenarioId) {
        ScenarioStatusResponse response = scenarioStatusService.getScenarioStatus(scenarioId);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }
}
