package com.example.controller;

import com.example.model.Task;
import com.example.service.TaskService;

import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * Controller for managing tasks in the JSF application
 * Uses @SessionScoped to maintain state during user session
 * Uses @Named to expose the bean to JSF views
 */
@Named("taskController")
@SessionScoped
public class TaskController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private TaskService taskService;

    // Form fields
    private String newTaskDescription = "";
    private Task selectedTask;

    // Filter options
    private String filterType = "all"; // all, pending, completed

    /**
     * Add a new task
     */
    public String addTask() {
        try {
            if (newTaskDescription != null && !newTaskDescription.trim().isEmpty()) {
                taskService.createTask(newTaskDescription);
                newTaskDescription = ""; // Clear the input field
                addMessage("Success", "Task added successfully!");
            } else {
                addMessage("Error", "Please enter a task description.");
            }
        } catch (Exception e) {
            addMessage("Error", "Failed to add task: " + e.getMessage());
        }
        return null; // Stay on the same page
    }

    /**
     * Toggle task completion status
     */
    public String toggleTaskCompletion(Task task) {
        try {
            taskService.toggleTaskCompletion(task.getId());
            String status = task.isCompleted() ? "marked as pending" : "marked as completed";
            addMessage("Success", "Task '" + task.getDescription() + "' " + status + "!");
        } catch (Exception e) {
            addMessage("Error", "Failed to update task: " + e.getMessage());
        }
        return null; // Stay on the same page
    }

    /**
     * Delete a task
     */
    public String deleteTask(Task task) {
        try {
            String taskDescription = task.getDescription();
            taskService.deleteTask(task.getId());
            addMessage("Success", "Task '" + taskDescription + "' deleted successfully!");
        } catch (Exception e) {
            addMessage("Error", "Failed to delete task: " + e.getMessage());
        }
        return null; // Stay on the same page
    }

    /**
     * Get all tasks based on current filter
     */
    public List<Task> getTasks() {
        switch (filterType) {
            case "pending":
                return taskService.getPendingTasks();
            case "completed":
                return taskService.getCompletedTasks();
            default:
                return taskService.getAllTasks();
        }
    }

    /**
     * Get task statistics
     */
    public TaskService.TaskStatistics getTaskStatistics() {
        return taskService.getTaskStatistics();
    }

    /**
     * Get completion percentage for progress bar
     */
    public int getCompletionPercentage() {
        return (int) Math.round(getTaskStatistics().getCompletionPercentage());
    }

    /**
     * Add a message to the growl component
     */
    private void addMessage(String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail));
    }


    // Getters and Setters
    public String getNewTaskDescription() {
        return newTaskDescription;
    }

    public void setNewTaskDescription(String newTaskDescription) {
        this.newTaskDescription = newTaskDescription;
    }

    public Task getSelectedTask() {
        return selectedTask;
    }

    public void setSelectedTask(Task selectedTask) {
        this.selectedTask = selectedTask;
    }

    public String getFilterType() {
        return filterType;
    }

    public void setFilterType(String filterType) {
        this.filterType = filterType;
    }

    /**
     * Check if there are any tasks
     */
    public boolean hasTasks() {
        return !getTasks().isEmpty();
    }

    /**
     * Get the number of tasks based on current filter
     */
    public int getTaskCount() {
        return getTasks().size();
    }

    /**
     * Get filter options for the select menu
     */
    public String[] getFilterOptions() {
        return new String[]{"all", "pending", "completed"};
    }

    /**
     * Get display label for filter type
     */
    public String getFilterLabel() {
        switch (filterType) {
            case "pending":
                return "Pending Tasks";
            case "completed":
                return "Completed Tasks";
            default:
                return "All Tasks";
        }
    }
}
