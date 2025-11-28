package com.example.todo_service.repository;

import com.example.todo_service.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByDueDateAndCompleted(LocalDate dueDate, Boolean completed);
    List<Task> findByDueDateBetweenAndCompleted(LocalDate start, LocalDate end, Boolean completed);
    List<Task> findByCompleted(Boolean completed);
    List<Task> findByDueDateBetween(LocalDate start, LocalDate end);
}