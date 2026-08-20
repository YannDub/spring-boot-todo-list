package com.todo.in.task;

import com.todo.Category;
import com.todo.Project;
import com.todo.Task;
import com.todo.exception.TaskTitleBlankException;
import com.todo.in.CategoryRepositoryMock;
import com.todo.in.ProjectRepositoryMock;
import com.todo.in.TaskRepositoryMock;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreateTaskUseCaseTest {

    @Test
    void execute_throw_exception_when_no_title() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var category = new Category(UUID.randomUUID(), project.uuid(), "Category", List.of(), false);
        final var task = new Task(UUID.randomUUID(), project.uuid(), category.id(), "Test", "test description", Instant.now());

        final var taskRepository = new TaskRepositoryMock(task, category);
        final var projectRepository = new CategoryRepositoryMock(category);

        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        assertThrows(TaskTitleBlankException.class, () -> createTaskUseCase.execute(null, null, category.id()));
    }

    @Test
    void execute_throw_exception_when_title_is_blank() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var category = new Category(UUID.randomUUID(), project.uuid(), "Category", List.of(), false);
        final var task = new Task(UUID.randomUUID(), project.uuid(), category.id(), "Test", "test description", Instant.now());

        final var taskRepository = new TaskRepositoryMock(task, category);
        final var projectRepository = new CategoryRepositoryMock(category);
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        assertThrows(TaskTitleBlankException.class, () -> createTaskUseCase.execute("  ", null, category.id()));
    }

    @Test
    void execute_success() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var category = new Category(UUID.randomUUID(), project.uuid(), "Category", List.of(), false);
        final var task = new Task(UUID.randomUUID(), project.uuid(), category.id(), "Test", "test description", Instant.now());

        final var taskRepository = new TaskRepositoryMock(task, category);
        final var projectRepository = new CategoryRepositoryMock(category);
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        final var result = createTaskUseCase.execute("Test", "test description", category.id());
        assertEquals("Test", result.title());
        assertEquals("test description", result.description());
        assertEquals(category.id(), result.categoryId());
    }
}