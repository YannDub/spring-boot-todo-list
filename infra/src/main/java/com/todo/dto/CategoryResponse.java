package com.todo.dto;

import com.todo.Category;

import java.util.List;
import java.util.UUID;

public record CategoryResponse(UUID id, String name, List<TaskResponse> tasks) {

    public static CategoryResponse from(final Category category) {
        final var taskResponses = category.tasks()
                .stream()
                .map(TaskResponse::from)
                .toList();
        return new CategoryResponse(
                category.id(),
                category.name(),
                taskResponses
        );
    }
}
