package com.github.potap322.taskmanager.task;

import com.github.potap322.taskmanager.security.CustomUserDetails;
import com.github.potap322.taskmanager.task.dto.TaskCreateRequest;
import com.github.potap322.taskmanager.task.dto.TaskResponse;
import com.github.potap322.taskmanager.user.User;
import com.github.potap322.taskmanager.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TaskResponse create(TaskCreateRequest request, CustomUserDetails actor) {
        User user = userRepository.getReferenceById(actor.getId());

        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());
        if (request.status() != null) {
            task.setStatus(request.status());
        } else {
            task.setStatus(TaskStatus.TODO);
        }
        if (request.priority() != null) {
            task.setPriority(request.priority());
        } else {
            task.setPriority(TaskPriority.MEDIUM);
        }

        task.setDueDate(request.dueDate());

        task.setOwner(user);

        Task savedTask = taskRepository.save(task);

        return new TaskResponse(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getDescription(),
                savedTask.getStatus(),
                savedTask.getPriority(),
                savedTask.getDueDate(),
                actor.getId(),
                actor.getUsername(),
                savedTask.getCreatedAt(),
                savedTask.getUpdatedAt()
        );

    }


}
