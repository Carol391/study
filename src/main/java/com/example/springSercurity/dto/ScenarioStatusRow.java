package com.example.springSercurity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ScenarioStatusRow {
    private String scenarioId;
    private String scenarioName;
    private String nodeId;
    private String path;
    private String fileVersion;
    private String status;

    private String serviceId;
    private String serviceName;
    private String groupName;
    private String bizName;
    private String version;
    private String pinedVersion;
    private String serviceStatus;

    private String planId;
    private String planName;
    private String planStatus;
    private String planNodeId;
    private String planPath;
}
