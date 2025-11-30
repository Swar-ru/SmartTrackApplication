package com.smarttrack.controller;

import com.smarttrack.dto.TaskRequest;
import com.smarttrack.dto.TaskResponse;
import com.smarttrack.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Задачи", description = "API для управления задачами пользователя")
@SecurityRequirement(name = "Bearer Authentication")
public class TaskController {
    @Autowired
    private TaskService taskService;

    @Operation(summary = "Получить все задачи пользователя", description = "Возвращает список всех задач текущего авторизованного пользователя")
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getUserTasks(Authentication authentication) {
        String userEmail = authentication.getName();
        List<TaskResponse> tasks = taskService.getUserTasks(userEmail);
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Создать новую задачу", description = "Создает новую задачу для текущего пользователя")
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            Authentication authentication,
            @Valid @RequestBody TaskRequest request) {
        try {
            String userEmail = authentication.getName();
            TaskResponse task = taskService.createTask(userEmail, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Обновить задачу", description = "Обновляет существующую задачу по ID")
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request) {
        try {
            String userEmail = authentication.getName();
            TaskResponse task = taskService.updateTask(userEmail, id, request);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Удалить задачу", description = "Удаляет задачу по ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            Authentication authentication,
            @PathVariable Long id) {
        try {
            String userEmail = authentication.getName();
            taskService.deleteTask(userEmail, id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}




