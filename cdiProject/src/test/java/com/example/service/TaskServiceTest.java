package com.example.service;

import com.example.model.Task;
import com.example.repository.TaskRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TaskService
 */
@RunWith(MockitoJUnitRunner.class)
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task testTask;

    @Before
    public void setUp() {
        testTask = new Task(1L, "Test task", false);
    }

    @Test
    public void testCreateTask() {
        // Given
        String description = "New task";
        when(taskRepository.save(any(Task.class))).thenReturn(testTask);

        // When
        Task result = taskService.createTask(description);

        // Then
        assertNotNull(result);
        verify(taskRepository).save(any(Task.class));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateTaskWithEmptyDescription() {
        // When
        taskService.createTask("");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCreateTaskWithNullDescription() {
        // When
        taskService.createTask(null);
    }

    @Test
    public void testCompleteTask() {
        // Given
        when(taskRepository.findById(1L)).thenReturn(Optional.of(testTask));
        when(taskRepository.update(any(Task.class))).thenReturn(testTask);

        // When
        Task result = taskService.completeTask(1L);

        // Then
        assertTrue(result.isCompleted());
        verify(taskRepository).update(testTask);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCompleteTaskNotFound() {
        // Given
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        taskService.completeTask(1L);
    }

    @Test
    public void testDeleteTask() {
        // Given
        when(taskRepository.deleteById(1L)).thenReturn(true);

        // When
        boolean result = taskService.deleteTask(1L);

        // Then
        assertTrue(result);
        verify(taskRepository).deleteById(1L);
    }

    @Test
    public void testGetTaskStatistics() {
        // Given
        when(taskRepository.count()).thenReturn(10L);
        when(taskRepository.countCompleted()).thenReturn(6L);
        when(taskRepository.countPending()).thenReturn(4L);

        // When
        TaskService.TaskStatistics stats = taskService.getTaskStatistics();

        // Then
        assertEquals(10L, stats.getTotal());
        assertEquals(6L, stats.getCompleted());
        assertEquals(4L, stats.getPending());
        assertEquals(60.0, stats.getCompletionPercentage(), 0.1);
    }
}
