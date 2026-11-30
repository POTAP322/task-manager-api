package com.github.potap322.taskmanager.task.dto;

import com.github.potap322.taskmanager.task.TaskPriority;
import com.github.potap322.taskmanager.task.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskUpdateRequest(
        @NotBlank @Size(max = 200)
        String title,
        @Size(max = 2000)
        String description,
        @NotNull
        TaskStatus status,
        @NotNull
        TaskPriority priority,
        LocalDate dueDate
) {
}
