package com.todo.in.task;

import com.todo.Category;
import com.todo.Project;
import com.todo.Task;
import com.todo.exception.TaskAlreadyCompleteException;
import com.todo.exception.TaskNotFoundException;
import com.todo.in.CategoryRepositoryMock;
import com.todo.in.TaskRepositoryMock;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class UpdateCategoryTaskUseCaseTest {

    @Test
    void execute_throw_when_task_not_found() {
        final var category = new Category(UUID.randomUUID(), UUID.randomUUID(), "Project", List.of(), false);

        final var taskRepository = new TaskRepositoryMock(null, category);
        final var categoryRepository = new CategoryRepositoryMock(category);

        final var useCase =  new UpdateCategoryTaskUseCase(taskRepository, categoryRepository);
        assertThrows(TaskNotFoundException.class, () -> useCase.execute(UUID.randomUUID()));
    }

    @Test
    void execute_success() {
        final var category = new Category(UUID.randomUUID(), UUID.randomUUID(), "Project", List.of(), false);
        final var task = new Task(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), "Test", "test description", Instant.now());

        final var taskRepository = new TaskRepositoryMock(task, category);
        final var categoryRepository = new CategoryRepositoryMock(category);
        final var useCase =  new UpdateCategoryTaskUseCase(taskRepository, categoryRepository);

        final var result = useCase.execute(task.uuid());

        assertEquals(category.id(), result.categoryId());
    }
}