package com.github.potap322.taskmanager.task;

import com.github.potap322.taskmanager.security.CustomUserDetails;
import com.github.potap322.taskmanager.task.dto.TaskCreateRequest;
import com.github.potap322.taskmanager.task.dto.TaskResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskCreateRequest request, @AuthenticationPrincipal CustomUserDetails actor ){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.create(request, actor));
    }

}
