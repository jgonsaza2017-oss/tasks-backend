package com.planificador.tasks_backend.service;

import com.planificador.tasks_backend.model.Task;
import com.planificador.tasks_backend.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Optional<Task> updateTask(Long id, Task updatedTask) {
        return taskRepository.findById(id).map(existing -> {
            existing.setName(updatedTask.getName());
            existing.setDescription(updatedTask.getDescription());
            existing.setAssignedTo(updatedTask.getAssignedTo());
            existing.setDueDate(updatedTask.getDueDate());
            existing.setStatus(updatedTask.getStatus());
            return taskRepository.save(existing);
        });
    }

    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }
}