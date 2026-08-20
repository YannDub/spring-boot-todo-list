package com.todo.in.task;

import com.todo.Category;
import com.todo.Task;
import com.todo.exception.CategoryNotFoundException;
import com.todo.exception.TaskNotFoundException;
import com.todo.out.CategoryRepository;
import com.todo.out.TaskRepository;

import java.util.UUID;

public class UpdateCategoryTaskUseCase {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    public UpdateCategoryTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
    }

    public Task execute(final UUID uuid) {
        final var task = taskRepository.findById(uuid)
                .orElseThrow(() -> new TaskNotFoundException("No such task"));
        final var category = categoryRepository.findById(uuid)
                .orElseThrow(() -> new CategoryNotFoundException("No such category"));

        categoryRepository.findById(task.categoryId())
                .ifPresent(oldCategory -> removeTask(oldCategory, task));

        final var newTask = task.changeCategory(category);
        final var newCategory = category.addTask(newTask);

        categoryRepository.save(newCategory);
        return taskRepository.save(newTask);
    }

    private void removeTask(final Category oldCategory, final Task task) {
        final var newCategory = oldCategory.removeTask(task);
        categoryRepository.save(newCategory);
    }
}
