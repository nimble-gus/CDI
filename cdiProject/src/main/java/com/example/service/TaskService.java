package com.example.service;

import com.example.model.Task;
import com.example.repository.TaskRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Task business logic
 * Uses @ApplicationScoped to maintain service state across all sessions
 */
@ApplicationScoped
public class TaskService {

    @Inject
    private TaskRepository taskRepository;

    /**
     * Create a new task
     */
    public Task createTask(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Task description cannot be empty");
        }
        
        Task task = new Task(description.trim());
        return taskRepository.save(task);
    }

    /**
     * Get all tasks
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAllOrderedByCreatedAt();
    }

    /**
     * Get completed tasks
     */
    public List<Task> getCompletedTasks() {
        return taskRepository.findCompleted();
    }

    /**
     * Get pending tasks
     */
    public List<Task> getPendingTasks() {
        return taskRepository.findPending();
    }

    /**
     * Find task by ID
     */
    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }

    /**
     * Mark a task as completed
     */
    public Task completeTask(Long id) {
        Optional<Task> taskOpt = taskRepository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setCompleted(true);
            return taskRepository.update(task);
        }
        throw new IllegalArgumentException("Task not found with ID: " + id);
    }

    /**
     * Mark a task as pending (uncomplete)
     */
    public Task uncompleteTask(Long id) {
        Optional<Task> taskOpt = taskRepository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setCompleted(false);
            return taskRepository.update(task);
        }
        throw new IllegalArgumentException("Task not found with ID: " + id);
    }

    /**
     * Toggle task completion status
     */
    public Task toggleTaskCompletion(Long id) {
        Optional<Task> taskOpt = taskRepository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setCompleted(!task.isCompleted());
            return taskRepository.update(task);
        }
        throw new IllegalArgumentException("Task not found with ID: " + id);
    }

    /**
     * Update task description
     */
    public Task updateTaskDescription(Long id, String newDescription) {
        if (newDescription == null || newDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Task description cannot be empty");
        }
        
        Optional<Task> taskOpt = taskRepository.findById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            task.setDescription(newDescription.trim());
            return taskRepository.update(task);
        }
        throw new IllegalArgumentException("Task not found with ID: " + id);
    }

    /**
     * Delete a task
     */
    public boolean deleteTask(Long id) {
        return taskRepository.deleteById(id);
    }

    /**
     * Get task statistics
     */
    public TaskStatistics getTaskStatistics() {
        long total = taskRepository.count();
        long completed = taskRepository.countCompleted();
        long pending = taskRepository.countPending();
        
        return new TaskStatistics(total, completed, pending);
    }

    /**
     * Inner class for task statistics
     */
    public static class TaskStatistics {
        private final long total;
        private final long completed;
        private final long pending;

        public TaskStatistics(long total, long completed, long pending) {
            this.total = total;
            this.completed = completed;
            this.pending = pending;
        }

        public long getTotal() {
            return total;
        }

        public long getCompleted() {
            return completed;
        }

        public long getPending() {
            return pending;
        }

        public double getCompletionPercentage() {
            if (total == 0) return 0.0;
            return (double) completed / total * 100;
        }
    }
}
