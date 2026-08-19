package com.todo.in.task;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.exception.ProjectNotFoundException;
import com.todo.exception.TaskTitleBlankException;
import com.todo.out.ProjectRepository;
import com.todo.out.TaskRepository;

import java.time.Instant;
import java.util.UUID;

public class CreateTaskUseCase {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    public CreateTaskUseCase(final TaskRepository taskRepository, final ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    public Task execute(final String title, final String description, final UUID projectId) {
        final var project = projectRepository.findById(projectId);
        if (project.isEmpty()) {
            throw new ProjectNotFoundException("Project not found");
        }

        if (title == null || title.isBlank()) {
            throw new TaskTitleBlankException("title cannot be null");
        }

        final var task = new Task(null, projectId, title, description, Instant.now(), TaskStatus.TODO);
        return taskRepository.save(task);
    }
}
