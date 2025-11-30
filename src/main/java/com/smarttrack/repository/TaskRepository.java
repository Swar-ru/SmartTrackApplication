package com.smarttrack.repository;

import com.smarttrack.entity.Task;
import com.smarttrack.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUserId(Long userId);
    List<Task> findByUserIdAndStatus(Long userId, TaskStatus status);
    List<Task> findByTaskGroupId(Long taskGroupId);
    
    // Явный JPQL запрос для статистики по статусам
    @Query("SELECT t.status, COUNT(t) FROM Task t GROUP BY t.status")
    List<Object[]> countTasksByStatus();
    
    // Явный JPQL запрос для статистики по группам
    @Query("SELECT COALESCE(tg.name, 'Без группы'), COUNT(t) FROM Task t LEFT JOIN t.taskGroup tg GROUP BY tg.name")
    List<Object[]> countTasksByGroup();
    
    // Статистика по статусам для конкретного пользователя
    @Query("SELECT t.status, COUNT(t) FROM Task t WHERE t.user.id = :userId GROUP BY t.status")
    List<Object[]> countTasksByStatusForUser(@Param("userId") Long userId);
}





