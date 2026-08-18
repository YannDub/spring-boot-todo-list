package com.todo.in;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.out.TaskRepository;

import java.time.Instant;

public class CreateTaskUseCase {

    private final TaskRepository taskRepository;

    public CreateTaskUseCase(final TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task execute(final String title, final String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title cannot be null");
        }

        final var task = new Task(null, title, description, Instant.now(), TaskStatus.TODO);
        return taskRepository.save(task);
    }
}
