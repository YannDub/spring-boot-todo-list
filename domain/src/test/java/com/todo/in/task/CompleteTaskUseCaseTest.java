package com.todo.in.task;

import com.todo.Project;
import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.exception.TaskAlreadyCompleteException;
import com.todo.exception.TaskNotFoundException;
import com.todo.in.TaskRepositoryMock;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CompleteTaskUseCaseTest {

    @Test
    public void execute_throw_when_task_not_found() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());

        final var taskRepository = new TaskRepositoryMock(null, project);
        final var useCase =  new CompleteTaskUseCase(taskRepository);
        assertThrows(TaskNotFoundException.class, () -> useCase.execute(UUID.randomUUID()));
    }

    @Test
    public void execute_throw_when_task_already_complete() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var task = new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.DONE);

        final var taskRepository = new TaskRepositoryMock(task, project);
        final var useCase =  new CompleteTaskUseCase(taskRepository);
        final var result = taskRepository.save(new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.DONE));

        assertThrows(TaskAlreadyCompleteException.class, () -> useCase.execute(result.uuid()));
    }

    @Test
    public void execute_success() {
        final var project = new Project(UUID.randomUUID(), "Project", "", List.of());
        final var task = new Task(UUID.randomUUID(), project.uuid(), "Test", "test description", Instant.now(), TaskStatus.TODO);

        final var taskRepository = new TaskRepositoryMock(task, project);
        final var useCase =  new CompleteTaskUseCase(taskRepository);

        final var result = useCase.execute(task.uuid());

        assertEquals(TaskStatus.DONE, result.status());
    }
}