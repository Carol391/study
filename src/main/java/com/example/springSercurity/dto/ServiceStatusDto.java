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
public class ServiceStatusDto {
    private String serviceId;
    private String serviceName;
    private String groupName;
    private String bizName;
    private String version;
    private String pinedVersion;
    private String serviceStatus;
}
