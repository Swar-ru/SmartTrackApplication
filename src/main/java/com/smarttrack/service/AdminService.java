package com.smarttrack.service;

import com.smarttrack.dto.StatisticsResponse;
import com.smarttrack.dto.TaskGroupResponse;
import com.smarttrack.dto.TaskResponse;
import com.smarttrack.dto.UserResponse;
import com.smarttrack.entity.Task;
import com.smarttrack.entity.TaskGroup;
import com.smarttrack.repository.TaskGroupRepository;
import com.smarttrack.repository.TaskRepository;
import com.smarttrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskGroupRepository taskGroupRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> {
                    Long taskCount = (long) taskRepository.findByUserId(user.getId()).size();
                    return new UserResponse(user.getId(), user.getEmail(), user.getRole(), taskCount);
                })
                .collect(Collectors.toList());
    }

    public List<TaskResponse> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<TaskGroupResponse> getAllGroups() {
        return taskGroupRepository.findAll().stream()
                .map(group -> {
                    Long taskCount = (long) taskRepository.findByTaskGroupId(group.getId()).size();
                    return new TaskGroupResponse(group.getId(), group.getName(), taskCount);
                })
                .collect(Collectors.toList());
    }

    public List<TaskResponse> getUserTasks(Long userId) {
        return taskRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public StatisticsResponse getStatistics() {
        // Используем явные JPQL запросы из репозитория
        List<Object[]> statusStats = taskRepository.countTasksByStatus();
        List<Object[]> groupStats = taskRepository.countTasksByGroup();

        Map<String, Long> tasksByStatus = new HashMap<>();
        for (Object[] stat : statusStats) {
            tasksByStatus.put(stat[0].toString(), (Long) stat[1]);
        }

        Map<String, Long> tasksByGroup = new HashMap<>();
        for (Object[] stat : groupStats) {
            tasksByGroup.put(stat[0].toString(), (Long) stat[1]);
        }

        return new StatisticsResponse(
                tasksByStatus,
                tasksByGroup,
                (long) taskRepository.count(),
                userRepository.count(),
                taskGroupRepository.count()
        );
    }

    private TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        if (task.getTaskGroup() != null) {
            response.setTaskGroupId(task.getTaskGroup().getId());
            response.setTaskGroupName(task.getTaskGroup().getName());
        }
        return response;
    }
}

