package com.smarttrack.service;

import com.smarttrack.dto.TaskGroupRequest;
import com.smarttrack.dto.TaskGroupResponse;
import com.smarttrack.entity.TaskGroup;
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
public class TaskGroupService {
    @Autowired
    private TaskGroupRepository taskGroupRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    public List<TaskGroupResponse> getUserGroups(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        return taskGroupRepository.findByUserId(user.getId()).stream()
                .map(group -> {
                    Long taskCount = (long) taskRepository.findByTaskGroupId(group.getId()).size();
                    return new TaskGroupResponse(group.getId(), group.getName(), taskCount);
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public TaskGroupResponse createGroup(String userEmail, TaskGroupRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        TaskGroup group = new TaskGroup();
        group.setName(request.getName());
        group.setUser(user);

        group = taskGroupRepository.save(group);
        return new TaskGroupResponse(group.getId(), group.getName(), 0L);
    }

    @Transactional
    public TaskGroupResponse updateGroup(String userEmail, Long groupId, TaskGroupRequest request) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        TaskGroup group = taskGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа задач не найдена"));

        if (!group.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Группа задач принадлежит другому пользователю");
        }

        group.setName(request.getName());
        group = taskGroupRepository.save(group);

        Long taskCount = (long) taskRepository.findByTaskGroupId(group.getId()).size();
        return new TaskGroupResponse(group.getId(), group.getName(), taskCount);
    }

    @Transactional
    public void deleteGroup(String userEmail, Long groupId) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        TaskGroup group = taskGroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Группа задач не найдена"));

        if (!group.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Группа задач принадлежит другому пользователю");
        }

        taskGroupRepository.delete(group);
    }
}





