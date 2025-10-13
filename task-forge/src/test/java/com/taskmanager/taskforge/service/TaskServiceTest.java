package com.taskmanager.taskforge.service;

import com.taskmanager.taskforge.dto.TaskRequestDto;
import com.taskmanager.taskforge.exception.ResourceNotFoundException;
import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.model.User;
import com.taskmanager.taskforge.repository.TaskRepository;
import com.taskmanager.taskforge.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskService taskService;

    private UserDetails mockUserDetails;
    private User mockUser;

    @BeforeEach
    void setUp() {
        mockUserDetails = Mockito.mock(UserDetails.class);
        mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("testuser");
        Mockito.when(mockUserDetails.getUsername()).thenReturn("testuser");
        Mockito.when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
    }

    @Test
    void whenGetTaskByIdAndTaskExistsAndUserIsOwner_shouldReturnTask() {
        Task task = new Task();
        task.setId(1L);
        task.setUser(mockUser);

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task actualTask = taskService.getTaskById(1L, mockUserDetails);

        assertNotNull(actualTask);
        assertEquals(1L, actualTask.getId());
    }

    @Test
    void whenGetTaskByIdAndUserIsNotOwner_shouldThrowException() {
        User anotherUser = new User();
        anotherUser.setId(2L);
        Task task = new Task();
        task.setId(1L);
        task.setUser(anotherUser);

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(1L, mockUserDetails));
    }

    @Test
    void whenGetAllTasks_shouldReturnOnlyUserTasks() {
        Task task = new Task();
        task.setUser(mockUser);
        Mockito.when(taskRepository.findAllByUserId(mockUser.getId())).thenReturn(List.of(task));

        List<Task> actualTasks = taskService.getAllTasks(mockUserDetails);

        assertNotNull(actualTasks);
        assertEquals(1, actualTasks.size());
    }

    @Test
    void whenCreateTask_shouldReturnSavedTaskWithUser() {
        TaskRequestDto taskDto = new TaskRequestDto();
        taskDto.setTitle("New Task");

        Mockito.when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task actualTask = taskService.createTask(taskDto, mockUserDetails);

        assertNotNull(actualTask);
        assertNotNull(actualTask.getUser());
        assertEquals("testuser", actualTask.getUser().getUsername());
    }

    @Test
    void whenDeleteTaskAndUserIsOwner_shouldDeleteSuccessfully() {
        Task task = new Task();
        task.setId(1L);
        task.setUser(mockUser);

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskService.deleteTask(1L, mockUserDetails);

        verify(taskRepository).delete(task);
    }

    @Test
    void whenDeleteTaskAndUserIsNotOwner_shouldThrowException() {
        User anotherUser = new User();
        anotherUser.setId(2L);
        Task task = new Task();
        task.setId(1L);
        task.setUser(anotherUser);

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        assertThrows(ResourceNotFoundException.class, () -> taskService.deleteTask(1L, mockUserDetails));
    }

    @Test
    void whenUpdateTaskAndUserIsOwner_shouldReturnUpdatedTask() {
        Task existingTask = new Task();
        existingTask.setId(1L);
        existingTask.setTitle("Original");
        existingTask.setUser(mockUser);

        TaskRequestDto updatedDetails = new TaskRequestDto();
        updatedDetails.setTitle("Updated");

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(existingTask));
        Mockito.when(taskRepository.save(any(Task.class))).thenReturn(existingTask);

        Task actualTask = taskService.updateTask(1L, updatedDetails, mockUserDetails);

        assertNotNull(actualTask);
        assertEquals("Updated", actualTask.getTitle());
    }

    @Test
    void whenUpdateTaskAndUserIsNotOwner_shouldThrowException() {
        User anotherUser = new User();
        anotherUser.setId(2L);
        Task existingTask = new Task();
        existingTask.setId(1L);
        existingTask.setUser(anotherUser);

        TaskRequestDto updatedDetails = new TaskRequestDto();

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(existingTask));

        assertThrows(ResourceNotFoundException.class, () -> taskService.updateTask(1L, updatedDetails, mockUserDetails));
    }
}