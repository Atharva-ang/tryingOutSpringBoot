package com.taskmanager.taskforge.dto;
import lombok.Data;
import lombok.Setter;

@Data
public class TaskResponseDto {
    @Setter
    private Long Id;
    private String title;
    private String description;
    private boolean completed;
    private Long userId;

}
