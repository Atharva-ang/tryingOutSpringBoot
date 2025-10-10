package com.taskmanager.taskforge.service;


import com.taskmanager.taskforge.exception.ResourceNotFoundException;
import com.taskmanager.taskforge.model.Task;
import com.taskmanager.taskforge.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;
    @InjectMocks
    private TaskService taskService;

    //Get tasks by ID
    @Test
    void whenTaskExists_shouldGetTheTaskById() {
        Task task1 = new Task();
        task1.setId(1L);
        task1.setTitle("Task 1");

//        Task task2 = new Task();
//        task2.setId(2L);
//        task2.setTitle("Task 2");

        Mockito.when(taskRepository.findById(1L)).thenReturn(Optional.of(task1));

        Task actualTask = taskService.getTaskById(1L);


        assertNotNull(actualTask);
        assertEquals(1L, actualTask.getId());

    }

    @Test
    void whenTaskDoesNotExist_shouldThrowException() {
        Long nonExistentTaskId = 99L;
        Mockito.when(taskRepository.findById(nonExistentTaskId)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> taskService.getTaskById(nonExistentTaskId));
    }

    // Get all tasks
    @Test
    void whenTasksExist_shouldGetAllTasks() {
        Task task1 = new Task();
        task1.setId(1L);
        task1.setTitle("Task 1");

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTitle("Task 2");

        List<Task> taskList = new ArrayList<>();
        taskList.add(task1);
        taskList.add(task2);

        Mockito.when(taskRepository.findAll()).thenReturn(taskList);

        List<Task> actualTasks = taskService.getAllTasks();

        assertNotNull(actualTasks);
        assertEquals(2, actualTasks.size());

    }

    @Test
    void whenTasksDontExist_shouldThrowException() {
        Mockito.when(taskRepository.findAll()).thenReturn(Collections.emptyList());

        List<Task> taskList = taskService.getAllTasks();

        assertNotNull(taskList);
        assertTrue(taskList.isEmpty());
    }

    //Now we get tyo Creating the tasks
    @Test
    void whenTaskIsSaved_shouldReturnTheSavedTask() {
        Task task1 = new Task();
        task1.setTitle("Task 1");

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTitle("Task 2");

        Mockito.when(taskRepository.save(any(Task.class))).thenReturn(task2);

        Task actualTask = taskService.createTask(task1);

        assertNotNull(actualTask);
        assertEquals(2, actualTask.getId());


    }
    //Time to delete task by ID
    @Test
    void whenTaskExists_IsDeleted_shouldDeleteTheTask() {
        Task task1 = new Task();
        task1.setId(1L);
        task1.setTitle("Task 1");

        Mockito.when(taskRepository.existsById(1L)).thenReturn(true);
        taskService.deleteTask(1L);


        verify (taskRepository).deleteById(task1.getId());
    }
}