package com.smarttrack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskGroupResponse {
    private Long id;
    private String name;
    private Long taskCount;
}





