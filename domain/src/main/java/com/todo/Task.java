package com.todo;

import java.time.Instant;
import java.util.UUID;

public record Task(UUID uuid, UUID projectId, UUID categoryId, String title, String description, Instant created) {

    public Task changeCategory(final Category category) {
        return new Task(uuid, projectId, category.id(), title, description, created);
    }
}
