package com.yoaz.taskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.yoaz.taskmanager.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // Method Name Query
    // SELECT * FROM tasks WHERE completed = :completed
    List<Task> findByCompleted(Boolean completed);

    List<Task> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT t FROM Task t WHERE t.completed = :completed")
    List<Task> findTasksByCompletionStatus(@Param("completed") Boolean completed);
}
