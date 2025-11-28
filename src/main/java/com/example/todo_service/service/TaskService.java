package com.example.todo_service.service;

import com.example.todo_service.entity.Task;
import com.example.todo_service.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepository taskRepository;
    
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    
    public List<Task> getTasksByCompletion(Boolean completed) {
        if (completed == null) {
            return getAllTasks();
        }
        return taskRepository.findByCompleted(completed);
    }
    
    public List<Task> getTasksByPeriodAndCompletion(String period, Boolean completed) {
        LocalDate start = LocalDate.now();
        LocalDate end = start;
        
        switch (period) {
            case "week":
                end = start.plusWeeks(1);
                break;
            case "month":
                end = start.plusMonths(1);
                break;
            case "today":
            default:
                end = start;
                break;
        }
        
        if (completed == null) {
            return taskRepository.findByDueDateBetween(start, end);
        }
        return taskRepository.findByDueDateBetweenAndCompleted(start, end, completed);
    }
    
    public List<Task> getTasksForToday(Boolean completed) {
        return taskRepository.findByDueDateAndCompleted(LocalDate.now(), completed);
    }
    
    public List<Task> getTasksForWeek(Boolean completed) {
        LocalDate start = LocalDate.now();
        LocalDate end = start.plusWeeks(1);
        return taskRepository.findByDueDateBetweenAndCompleted(start, end, completed);
    }
    
    public List<Task> getTasksForMonth(Boolean completed) {
        LocalDate start = LocalDate.now();
        LocalDate end = start.plusMonths(1);
        return taskRepository.findByDueDateBetweenAndCompleted(start, end, completed);
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id.longValue());
    }
    
    public Task createTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }
        return taskRepository.save(task);
    }
    
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id.longValue())
            .orElseThrow(() -> new RuntimeException("Task not found"));
        
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setDueDate(taskDetails.getDueDate());
        
        return taskRepository.save(task);
    }
    
    public Task toggleTaskCompletion(Long id) {
        Task task = taskRepository.findById(id.longValue())
            .orElseThrow(() -> new RuntimeException("Task not found"));
        
        task.setCompleted(!task.getCompleted());
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id.longValue());
    }
}