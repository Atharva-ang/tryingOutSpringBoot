package com.taskmanager.taskforge.controller;

import com.taskmanager.taskforge.dto.TaskRequestDto;
import com.taskmanager.taskforge.dto.TaskResponseDto;
import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody TaskRequestDto taskDto, @AuthenticationPrincipal UserDetails currentUser) {
        Task createdTask = taskService.createTask(taskDto, currentUser);
        TaskResponseDto responseDto = convertToResponseDto(createdTask);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks(@AuthenticationPrincipal UserDetails currentUser) {
        List<Task> tasks = taskService.getAllTasks(currentUser);
        List<TaskResponseDto> responseDtos = tasks.stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id, @AuthenticationPrincipal UserDetails currentUser) {
        Task task = taskService.getTaskById(id, currentUser);
        TaskResponseDto responseDto = convertToResponseDto(task);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable Long id, @RequestBody TaskRequestDto taskDto, @AuthenticationPrincipal UserDetails currentUser) {
        Task updatedTask = taskService.updateTask(id, taskDto, currentUser);
        TaskResponseDto responseDto = convertToResponseDto(updatedTask);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, @AuthenticationPrincipal UserDetails currentUser) {
        taskService.deleteTask(id, currentUser);
        return ResponseEntity.noContent().build();
    }

    private TaskResponseDto convertToResponseDto(Task task) {
        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.isCompleted());
        if (task.getUser() != null) {
            dto.setUserId(task.getUser().getId());
        }
        return dto;
    }
}