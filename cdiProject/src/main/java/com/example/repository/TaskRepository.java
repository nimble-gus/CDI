package com.example.repository;

import com.example.model.Task;

import javax.enterprise.context.ApplicationScoped;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-memory repository for Task entities
 * Uses @ApplicationScoped to maintain data across all sessions
 */
@ApplicationScoped
public class TaskRepository {
    
    private final Map<Long, Task> tasks = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * Save a new task
     */
    public Task save(Task task) {
        if (task.getId() == null) {
            task.setId(idGenerator.getAndIncrement());
        }
        tasks.put(task.getId(), task);
        return task;
    }

    /**
     * Find a task by ID
     */
    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    /**
     * Get all tasks
     */
    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    /**
     * Get all tasks sorted by creation date (newest first)
     */
    public List<Task> findAllOrderedByCreatedAt() {
        return tasks.values().stream()
                .sorted((t1, t2) -> t2.getCreatedAt().compareTo(t1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Get completed tasks
     */
    public List<Task> findCompleted() {
        return tasks.values().stream()
                .filter(Task::isCompleted)
                .sorted((t1, t2) -> t2.getCreatedAt().compareTo(t1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Get pending tasks
     */
    public List<Task> findPending() {
        return tasks.values().stream()
                .filter(task -> !task.isCompleted())
                .sorted((t1, t2) -> t2.getCreatedAt().compareTo(t1.getCreatedAt()))
                .collect(Collectors.toList());
    }

    /**
     * Update an existing task
     */
    public Task update(Task task) {
        if (task.getId() != null && tasks.containsKey(task.getId())) {
            tasks.put(task.getId(), task);
            return task;
        }
        throw new IllegalArgumentException("Task not found for update: " + task.getId());
    }

    /**
     * Delete a task by ID
     */
    public boolean deleteById(Long id) {
        return tasks.remove(id) != null;
    }

    /**
     * Delete a task
     */
    public boolean delete(Task task) {
        if (task.getId() != null) {
            return deleteById(task.getId());
        }
        return false;
    }

    /**
     * Count total tasks
     */
    public long count() {
        return tasks.size();
    }

    /**
     * Count completed tasks
     */
    public long countCompleted() {
        return tasks.values().stream()
                .mapToLong(task -> task.isCompleted() ? 1 : 0)
                .sum();
    }

    /**
     * Count pending tasks
     */
    public long countPending() {
        return count() - countCompleted();
    }

    /**
     * Clear all tasks (useful for testing)
     */
    public void clear() {
        tasks.clear();
        idGenerator.set(1);
    }
}
