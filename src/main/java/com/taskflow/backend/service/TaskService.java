package com.taskflow.backend.service;
import com.taskflow.backend.entity.TaskPriority;
import com.taskflow.backend.entity.TaskStatus;
import com.taskflow.backend.entity.Task;
import com.taskflow.backend.repository.TaskRepository;
import com.taskflow.backend.entity.TaskStatus;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    // Constructor injection
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // READ ALL
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // READ ONE
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Task not found with ID: " + id
                        )
                );
    }

    // UPDATE
    public Task updateTask(Long id, Task updatedTask) {

        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(existingTask);
    }

    // DELETE
    public void deleteTask(Long id) {
        Task existingTask = getTaskById(id);
        taskRepository.delete(existingTask);
    }
    public List<Task> searchAndFilterTasks(
            String title,
            TaskStatus status,
            TaskPriority priority
    ) {
        if (title != null && !title.isBlank()) {
            return taskRepository.findByTitleContainingIgnoreCase(title);
        }

        if (status != null && priority != null) {
            return taskRepository.findByStatusAndPriority(status, priority);
        }

        if (status != null) {
            return taskRepository.findByStatus(status);
        }

        if (priority != null) {
            return taskRepository.findByPriority(priority);
        }

        return taskRepository.findAll();
    }
}