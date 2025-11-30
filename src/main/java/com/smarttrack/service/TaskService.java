package com.smarttrack.service;

import com.smarttrack.dto.TaskRequest;
import com.smarttrack.dto.TaskResponse;
import com.smarttrack.entity.Task;
import com.smarttrack.entity.TaskGroup;
import com.smarttrack.entity.TaskStatus;
import com.smarttrack.entity.User;
import com.smarttrack.repository.TaskGroupRepository;
import com.smarttrack.repository.TaskRepository;
import com.smarttrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskGroupRepository taskGroupRepository;

    public List<TaskResponse> getUserTasks(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        return taskRepository.findByUserId(user.getId()).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskResponse createTask(String userEmail, TaskRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus() != null ? request.getStatus() : TaskStatus.PLANNED);
        task.setUser(user);

        if (request.getTaskGroupId() != null) {
            TaskGroup taskGroup = taskGroupRepository.findById(request.getTaskGroupId())
                    .orElseThrow(() -> new RuntimeException("Группа задач не найдена"));
            if (!taskGroup.getUser().getId().equals(user.getId())) {
                throw new RuntimeException("Группа задач принадлежит другому пользователю");
            }
            task.setTaskGroup(taskGroup);
        }

        task = taskRepository.save(task);
        return toResponse(task);
    }

    @Transactional
    public TaskResponse updateTask(String userEmail, Long taskId, TaskRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Задача не найдена"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Задача принадлежит другому пользователю");
        }

        task.setTitle(request.getTitle());
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            task.setStatus(request.getStatus());
        }

        if (request.getTaskGroupId() != null) {
            TaskGroup taskGroup = taskGroupRepository.findById(request.getTaskGroupId())
                    .orElseThrow(() -> new RuntimeException("Группа задач не найдена"));
            if (!taskGroup.getUser().getId().equals(user.getId())) {
                throw new RuntimeException("Группа задач принадлежит другому пользователю");
            }
            task.setTaskGroup(taskGroup);
        } else {
            task.setTaskGroup(null);
        }

        task = taskRepository.save(task);
        return toResponse(task);
    }

    @Transactional
    public void deleteTask(String userEmail, Long taskId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Задача не найдена"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Задача принадлежит другому пользователю");
        }

        taskRepository.delete(task);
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





