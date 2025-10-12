package com.taskmanager.taskforge.dto;


import lombok.Data;

@Data
public class TaskRequestDto {
    private Long id;
    private String title;
    private String description;
    private boolean completed;
    private Long userId;
}
