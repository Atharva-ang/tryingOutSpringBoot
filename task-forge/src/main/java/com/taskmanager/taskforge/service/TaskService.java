package com.taskmanager.taskforge.service;

import com.taskmanager.taskforge.exception.ResourceNotFoundException;
import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks;
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found" + id));
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public Task updateTask(Long taskId, Task taskDetails) {
        Task existingTask = taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("Task not found" + taskId));
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setCompleted(taskDetails.isCompleted());
        return taskRepository.save(existingTask);
    }

    public void deleteTask(Long taskId) {

        boolean exists = taskRepository.existsById(taskId);
        if (!exists) {

            System.out.println("Task with id " + taskId + " not found.");
            return;
        }

        taskRepository.deleteById(taskId);
    }

}