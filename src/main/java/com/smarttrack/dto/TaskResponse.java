package com.smarttrack.dto;

import com.smarttrack.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Long taskGroupId;
    private String taskGroupName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}





