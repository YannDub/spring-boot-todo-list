package com.todo.dto;

import com.todo.Task;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(UUID id, String title, String description, Instant createdAt) {

    public static TaskResponse from(final Task task) {
        return new TaskResponse(
                task.uuid(),
                task.title(),
                task.description(),
                task.created()
        );
    }
}
