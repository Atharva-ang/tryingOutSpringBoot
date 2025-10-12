package com.taskmanager.taskforge.service;

import com.taskmanager.taskforge.dto.TaskRequestDto;
import com.taskmanager.taskforge.exception.ResourceNotFoundException;
import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.model.User;
import com.taskmanager.taskforge.repository.TaskRepository;
import com.taskmanager.taskforge.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public List<Task> getAllTasks(UserDetails currentUserDetails) {
        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        return taskRepository.findAllByUserId(currentUser.getId());
    }

    public Task getTaskById(Long id, UserDetails currentUserDetails) {
        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Task task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task Not Found"));
        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("You do not have perimission to see this");
        }
        return task;
    }

    public Task createTask(TaskRequestDto taskDto, UserDetails currentUserDetails) {
        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        task.setCompleted(taskDto.isCompleted());
        task.setUser(currentUser);
        return taskRepository.save(task);
    }

    public Task updateTask(Long taskId, TaskRequestDto taskDetails, UserDetails currentUserDetails) {
        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Task existingTask = taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if(!existingTask.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("You do not have perimission to update this");
        }
        existingTask.setTitle(taskDetails.getTitle());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setCompleted(taskDetails.isCompleted());
        return taskRepository.save(existingTask);
    }

    public void deleteTask(Long taskId, UserDetails currentUserDetails) {

        User currentUser = userRepository.findByUsername(currentUserDetails.getUsername()).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Task task = taskRepository.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        if(!task.getUser().getId().equals(currentUser.getId())) {
            throw new ResourceNotFoundException("You do not have perimission to remove this");
        }
        taskRepository.delete(task);
    }

}