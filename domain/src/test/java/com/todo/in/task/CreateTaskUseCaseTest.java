package com.todo.in.task;

import com.todo.Project;
import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.exception.TaskTitleBlankException;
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
    public void execute_throw_exception_when_no_title() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var task = new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.DONE);

        final var taskRepository = new TaskRepositoryMock(task, project);
        final var projectRepository = new ProjectRepositoryMock(project);

        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        assertThrows(TaskTitleBlankException.class, () -> createTaskUseCase.execute(null, null, project.uuid()));
    }

    @Test
    public void execute_throw_exception_when_title_is_blank() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var task = new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.DONE);

        final var taskRepository = new TaskRepositoryMock(task, project);
        final var projectRepository = new ProjectRepositoryMock(project);
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        assertThrows(TaskTitleBlankException.class, () -> createTaskUseCase.execute("  ", null, project.uuid()));
    }

    @Test
    public void execute_success() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var task = new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.DONE);

        final var taskRepository = new TaskRepositoryMock(task, project);
        final var projectRepository = new ProjectRepositoryMock(project);
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository, projectRepository);

        final var result = createTaskUseCase.execute("Test", "test description", project.uuid());
        assertEquals("Test", result.title());
        assertEquals("test description", result.description());
        assertEquals(TaskStatus.TODO, result.status());
    }
}