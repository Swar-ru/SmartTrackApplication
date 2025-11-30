package com.smarttrack.controller;

import com.smarttrack.dto.TaskGroupRequest;
import com.smarttrack.dto.TaskGroupResponse;
import com.smarttrack.service.TaskGroupService;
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
@RequestMapping("/api/groups")
@Tag(name = "Группы задач", description = "API для управления группами задач пользователя")
@SecurityRequirement(name = "Bearer Authentication")
public class TaskGroupController {
    @Autowired
    private TaskGroupService taskGroupService;

    @Operation(summary = "Получить все группы задач пользователя", description = "Возвращает список всех групп задач текущего авторизованного пользователя")
    @GetMapping
    public ResponseEntity<List<TaskGroupResponse>> getUserGroups(Authentication authentication) {
        String userEmail = authentication.getName();
        List<TaskGroupResponse> groups = taskGroupService.getUserGroups(userEmail);
        return ResponseEntity.ok(groups);
    }

    @Operation(summary = "Создать новую группу задач", description = "Создает новую группу задач для текущего пользователя")
    @PostMapping
    public ResponseEntity<TaskGroupResponse> createGroup(
            Authentication authentication,
            @Valid @RequestBody TaskGroupRequest request) {
        try {
            String userEmail = authentication.getName();
            TaskGroupResponse group = taskGroupService.createGroup(userEmail, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(group);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Переименовать группу задач", description = "Обновляет название группы задач по ID")
    @PutMapping("/{id}")
    public ResponseEntity<TaskGroupResponse> updateGroup(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody TaskGroupRequest request) {
        try {
            String userEmail = authentication.getName();
            TaskGroupResponse group = taskGroupService.updateGroup(userEmail, id, request);
            return ResponseEntity.ok(group);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Удалить группу задач", description = "Удаляет группу задач по ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroup(
            Authentication authentication,
            @PathVariable Long id) {
        try {
            String userEmail = authentication.getName();
            taskGroupService.deleteGroup(userEmail, id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}




