package com.todo.in.task;

import com.todo.Task;
import com.todo.exception.CategoryNotFoundException;
import com.todo.out.CategoryRepository;
import com.todo.out.TaskRepository;

import java.util.List;
import java.util.UUID;

public class GetTaskUseCase {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    public GetTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Task> execute(final UUID categoryId) {
        if (categoryId == null) {
            return taskRepository.findAll();
        }

        final var category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        return taskRepository.findByCategory(category);
    }
}
