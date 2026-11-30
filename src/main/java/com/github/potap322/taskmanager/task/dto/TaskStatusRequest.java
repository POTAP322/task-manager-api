package com.github.potap322.taskmanager.task.dto;

import com.github.potap322.taskmanager.task.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record TaskStatusRequest(
        @NotNull
        TaskStatus status
) {
}
