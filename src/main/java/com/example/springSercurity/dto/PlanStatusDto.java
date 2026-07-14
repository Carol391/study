package com.example.springSercurity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanStatusDto {
    private String planId;
    private String planName;
    private String planStatus;
    private String planNodeId;
    private String planPath;
}
