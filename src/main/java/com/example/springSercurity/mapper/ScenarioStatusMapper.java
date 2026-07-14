package com.example.springSercurity.mapper;

import com.example.springSercurity.dto.ScenarioStatusRow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ScenarioStatusMapper {

    List<ScenarioStatusRow> selectScenarioStatus(@Param("scenarioId") String scenarioId);
}
