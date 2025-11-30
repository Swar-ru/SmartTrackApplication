package com.smarttrack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskGroupRequest {
    @NotBlank(message = "Название группы обязательно")
    private String name;
}





