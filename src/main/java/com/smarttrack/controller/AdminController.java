package com.smarttrack.controller;

import com.smarttrack.dto.StatisticsResponse;
import com.smarttrack.dto.TaskGroupResponse;
import com.smarttrack.dto.TaskResponse;
import com.smarttrack.dto.UserResponse;
import com.smarttrack.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Администратор", description = "API для административных функций (требуется роль ADMIN)")
@SecurityRequirement(name = "Bearer Authentication")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @Operation(summary = "Получить всех пользователей", description = "Возвращает список всех зарегистрированных пользователей (только для администраторов)")
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @Operation(summary = "Получить все задачи", description = "Возвращает список всех задач в системе (только для администраторов)")
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = adminService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Получить все группы задач", description = "Возвращает список всех групп задач в системе (только для администраторов)")
    @GetMapping("/groups")
    public ResponseEntity<List<TaskGroupResponse>> getAllGroups() {
        List<TaskGroupResponse> groups = adminService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    @Operation(summary = "Получить задачи пользователя", description = "Возвращает список всех задач указанного пользователя (только для администраторов)")
    @GetMapping("/users/{userId}/tasks")
    public ResponseEntity<List<TaskResponse>> getUserTasks(@PathVariable Long userId) {
        List<TaskResponse> tasks = adminService.getUserTasks(userId);
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Получить статистику", description = "Возвращает агрегированную статистику по задачам и группам (только для администраторов)")
    @GetMapping("/statistics")
    public ResponseEntity<StatisticsResponse> getStatistics() {
        StatisticsResponse statistics = adminService.getStatistics();
        return ResponseEntity.ok(statistics);
    }
}




