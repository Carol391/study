package com.example.springSercurity.service;

import com.example.springSercurity.dto.PlanStatusDto;
import com.example.springSercurity.dto.ScenarioStatusResponse;
import com.example.springSercurity.dto.ScenarioStatusRow;
import com.example.springSercurity.dto.ServiceStatusDto;
import com.example.springSercurity.mapper.ScenarioStatusMapper;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ScenarioStatusService {

    private final ScenarioStatusMapper scenarioStatusMapper;

    public ScenarioStatusService(ScenarioStatusMapper scenarioStatusMapper) {
        this.scenarioStatusMapper = scenarioStatusMapper;
    }

    public ScenarioStatusResponse getScenarioStatus(String scenarioId) {
        List<ScenarioStatusRow> rows = scenarioStatusMapper.selectScenarioStatus(scenarioId);
        if (rows == null || rows.isEmpty()) {
            return null;
        }

        ScenarioStatusRow first = rows.get(0);
        ScenarioStatusResponse response = ScenarioStatusResponse.builder()
                .scenarioId(first.getScenarioId())
                .scenarioName(first.getScenarioName())
                .nodeId(first.getNodeId())
                .path(first.getPath())
                .fileVersion(first.getFileVersion())
                .status(first.getStatus())
                .build();

        Map<String, ServiceStatusDto> services = new LinkedHashMap<>();
        Map<String, PlanStatusDto> plans = new LinkedHashMap<>();

        for (ScenarioStatusRow row : rows) {
            if (row.getServiceId() != null && !row.getServiceId().isEmpty()) {
                services.putIfAbsent(row.getServiceId(), ServiceStatusDto.builder()
                        .serviceId(row.getServiceId())
                        .serviceName(row.getServiceName())
                        .groupName(row.getGroupName())
                        .bizName(row.getBizName())
                        .version(row.getVersion())
                        .pinedVersion(row.getPinedVersion())
                        .serviceStatus(row.getServiceStatus())
                        .build());
            }
            if (row.getPlanId() != null && !row.getPlanId().isEmpty()) {
                plans.putIfAbsent(row.getPlanId(), PlanStatusDto.builder()
                        .planId(row.getPlanId())
                        .planName(row.getPlanName())
                        .planStatus(row.getPlanStatus())
                        .planNodeId(row.getPlanNodeId())
                        .planPath(row.getPlanPath())
                        .build());
            }
        }

        response.getServices().addAll(services.values());
        response.getPlans().addAll(plans.values());
        return response;
    }
}
