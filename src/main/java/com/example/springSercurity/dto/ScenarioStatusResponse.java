package com.example.springSercurity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScenarioStatusResponse {
    private String scenarioId;
    private String scenarioName;
    private String nodeId;
    private String path;
    private String fileVersion;
    private String status;

    @Builder.Default
    private List<ServiceStatusDto> services = new ArrayList<>();

    @Builder.Default
    private List<PlanStatusDto> plans = new ArrayList<>();
}
