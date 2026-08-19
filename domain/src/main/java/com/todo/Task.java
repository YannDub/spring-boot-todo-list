package com.todo;

import java.time.Instant;
import java.util.UUID;

public record Task(UUID uuid, UUID projectId, String title, String description, Instant created, TaskStatus status) {
    public Task complete() {
        return new Task(uuid, projectId, title, description, created, TaskStatus.DONE);
    }
}
