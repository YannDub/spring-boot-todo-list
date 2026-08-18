package com.todo.in;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.exception.TaskAlreadyCompleteException;
import com.todo.exception.TaskNotFoundException;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CompleteTaskUseCaseTest {

    @Test
    public void execute_throw_when_task_not_found() {
        final var taskRepository = new TaskRepositoryMock();
        final var useCase =  new CompleteTaskUseCase(taskRepository);
        assertThrows(TaskNotFoundException.class, () -> useCase.execute(UUID.randomUUID()));
    }

    @Test
    public void execute_throw_when_task_already_complete() {
        final var taskRepository = new TaskRepositoryMock();
        final var useCase =  new CompleteTaskUseCase(taskRepository);
        final var task = taskRepository.save(new Task(UUID.randomUUID(), "Test", "test description", Instant.now(), TaskStatus.DONE));

        assertThrows(TaskAlreadyCompleteException.class, () -> useCase.execute(task.uuid()));
    }

    @Test
    public void execute_success() {
        final var taskRepository = new TaskRepositoryMock();
        final var useCase =  new CompleteTaskUseCase(taskRepository);
        final var task = taskRepository.save(new Task(UUID.randomUUID(), "Test", "test description", Instant.now(), TaskStatus.TODO));

        final var result = useCase.execute(task.uuid());

        assertEquals(TaskStatus.DONE, result.status());
    }
}