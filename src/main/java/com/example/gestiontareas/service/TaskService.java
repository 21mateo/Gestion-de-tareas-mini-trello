package com.example.gestiontareas.service;

import com.example.gestiontareas.model.Task;
import com.example.gestiontareas.model.TaskStatus;
import com.example.gestiontareas.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Create task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // Get all tasks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Get task by ID
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // Update task
    public Task updateTask(Long id, Task updatedTask) {

        return taskRepository.findById(id)
                .map(task -> {

                    task.setTitle(updatedTask.getTitle());
                    task.setDescription(updatedTask.getDescription());
                    task.setStatus(updatedTask.getStatus());
                    task.setDueDate(updatedTask.getDueDate());

                    return taskRepository.save(task);

                }).orElseThrow(() ->
                        new RuntimeException("Task with id " + id + " not found"));
    }

    // Delete task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // Find tasks by status
    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    // Search tasks by title
    public List<Task> searchTasksByTitle(String title) {
        return taskRepository.findByTitleContaining(title);
    }
}