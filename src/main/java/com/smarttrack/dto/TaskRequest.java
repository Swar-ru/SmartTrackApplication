package com.smarttrack.dto;

import com.smarttrack.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskRequest {
    @NotBlank(message = "Название задачи обязательно")
    private String title;
    
    private String description;
    private TaskStatus status;
    private Long taskGroupId; // Может быть null
}





