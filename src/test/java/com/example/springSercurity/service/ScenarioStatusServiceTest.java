package com.example.springSercurity.service;

import com.example.springSercurity.dto.PlanStatusDto;
import com.example.springSercurity.dto.ScenarioStatusResponse;
import com.example.springSercurity.dto.ScenarioStatusRow;
import com.example.springSercurity.dto.ServiceStatusDto;
import com.example.springSercurity.mapper.ScenarioStatusMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ScenarioStatusServiceTest {

    @Mock
    private ScenarioStatusMapper scenarioStatusMapper;

    private ScenarioStatusService scenarioStatusService;

    @BeforeEach
    void setUp() {
        scenarioStatusService = new ScenarioStatusService(scenarioStatusMapper);
    }

    @Test
    void returnsNullWhenNoRows() {
        when(scenarioStatusMapper.selectScenarioStatus("sc-1")).thenReturn(Collections.emptyList());
        assertNull(scenarioStatusService.getScenarioStatus("sc-1"));
    }

    @Test
    void aggregatesServicesAndPlansWithoutDuplicates() {
        List<ScenarioStatusRow> rows = Arrays.asList(
                row("svc-1", "plan-1"),
                row("svc-1", "plan-2"),
                row("svc-2", "plan-1"),
                row("svc-2", "plan-2")
        );
        when(scenarioStatusMapper.selectScenarioStatus("sc-1")).thenReturn(rows);

        ScenarioStatusResponse response = scenarioStatusService.getScenarioStatus("sc-1");

        assertNotNull(response);
        assertEquals("sc-1", response.getScenarioId());
        assertEquals("Demo Scenario", response.getScenarioName());
        assertEquals("IMPACTING", response.getStatus());
        assertEquals(2, response.getServices().size());
        assertEquals(2, response.getPlans().size());

        ServiceStatusDto firstService = response.getServices().get(0);
        assertEquals("svc-1", firstService.getServiceId());
        assertEquals("IMPACTING", firstService.getServiceStatus());

        PlanStatusDto firstPlan = response.getPlans().get(0);
        assertEquals("plan-1", firstPlan.getPlanId());
        assertEquals("Plan One", firstPlan.getPlanName());
    }

    private ScenarioStatusRow row(String serviceId, String planId) {
        ScenarioStatusRow row = new ScenarioStatusRow();
        row.setScenarioId("sc-1");
        row.setScenarioName("Demo Scenario");
        row.setNodeId("node-1");
        row.setPath("Root/Folder");
        row.setFileVersion("1.0");
        row.setStatus("IMPACTING");
        row.setServiceId(serviceId);
        row.setServiceName("Service " + serviceId);
        row.setGroupName("G1");
        row.setBizName("B1");
        row.setVersion("2.0");
        row.setPinedVersion("1.0");
        row.setServiceStatus("IMPACTING");
        row.setPlanId(planId);
        row.setPlanName(planId.equals("plan-1") ? "Plan One" : "Plan Two");
        row.setPlanStatus("Y");
        row.setPlanNodeId("pn-" + planId);
        row.setPlanPath("Root/Plans");
        return row;
    }
}
