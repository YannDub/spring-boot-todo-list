package com.todo.in.project;

import com.todo.in.CategoryRepositoryMock;
import com.todo.in.ProjectRepositoryMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreateProjectUseCaseTest {

    @Test
    void execute_throw_exception_when_no_title() {
        final var repository = new ProjectRepositoryMock(null);
        final var categoryRepository = new CategoryRepositoryMock(null);

        final var createProjectUseCase = new CreateProjectUseCase(repository);
        assertThrows(IllegalArgumentException.class, () -> createProjectUseCase.execute("", null));

    }

    @Test
    void execute_throw_exception_when_title_is_blank() {
        final var repository = new ProjectRepositoryMock(null);
        final var categoryRepository = new CategoryRepositoryMock(null);

        final var createProjectUseCase = new CreateProjectUseCase(repository);
        assertThrows(IllegalArgumentException.class, () -> createProjectUseCase.execute("   ", null));
    }

    @Test
    void execute_success() {
        final var repository = new ProjectRepositoryMock(null);
        final var categoryRepository = new CategoryRepositoryMock(null);

        final var createProjectUseCase = new CreateProjectUseCase(repository);
        final var project = createProjectUseCase.execute("Test", "test description");

        assertEquals("Test", project.title());
        assertEquals("test description", project.description());
    }
}