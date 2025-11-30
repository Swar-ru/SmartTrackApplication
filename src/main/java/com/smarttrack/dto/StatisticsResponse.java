package com.smarttrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsResponse {
    private Map<String, Long> tasksByStatus;
    private Map<String, Long> tasksByGroup;
    private Long totalTasks;
    private Long totalUsers;
    private Long totalGroups;
}





