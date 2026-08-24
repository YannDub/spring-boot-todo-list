package com.todo.in.task;

import com.todo.Task;
import com.todo.exception.CategoryNotFoundException;
import com.todo.exception.TaskTitleBlankException;
import com.todo.out.CategoryRepository;
import com.todo.out.TaskRepository;

import java.time.Instant;
import java.util.UUID;

public class CreateTaskUseCase {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    public CreateTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
    }

    public Task execute(final String title, final String description, final UUID categoryId) {
        final var category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException("Category Not Found"));

        if (title == null || title.isBlank()) {
            throw new TaskTitleBlankException("title cannot be null");
        }

        final var task = new Task(UUID.randomUUID(), category.projectId(), categoryId, title, description, Instant.now());
        return taskRepository.save(task);
    }
}
