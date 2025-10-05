package com.taskmanager.taskforge.service;

import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.exception.ResourceNotFoundException;
import com.taskmanager.taskforge.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void whenTaskExists_getTaskById_shouldReturnTask() {
        // Arrange
        Long taskId = 1L; // Use a variable
        Task expectedTask = new Task();
        expectedTask.setId(taskId);
        // ...

        Mockito.when(taskRepository.findById(taskId)).thenReturn(Optional.of(expectedTask)); // Use the variable

        // Act
        Task actualTask = taskService.getTaskById(taskId); // Use the SAME variable

        // Assert
        assertNotNull(actualTask);
        assertEquals(taskId, actualTask.getId());
    }

    @Test
    void whenTaskDoesNotExist_getTaskById_shouldThrowResourceNotFoundException() {

        Long nonExistentId = 99L;
        Mockito.when(taskRepository.findById(nonExistentId)).thenReturn(Optional.empty());


        assertThrows(ResourceNotFoundException.class, () -> {
            taskService.getTaskById(nonExistentId);
        });
    }
}