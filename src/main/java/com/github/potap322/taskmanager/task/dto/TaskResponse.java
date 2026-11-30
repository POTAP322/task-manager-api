package com.github.potap322.taskmanager.task.dto;

import com.github.potap322.taskmanager.task.Task;
import com.github.potap322.taskmanager.task.TaskPriority;
import com.github.potap322.taskmanager.task.TaskStatus;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        Long ownerId,
        String ownerUsername,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}