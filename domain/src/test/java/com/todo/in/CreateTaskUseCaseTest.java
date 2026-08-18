package com.todo.in;

import com.todo.TaskStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreateTaskUseCaseTest {

    @Test
    public void execute_throw_exception_when_no_title() {
        final var taskRepository = new TaskRepositoryMock();
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository);

        assertThrows(IllegalArgumentException.class, () -> createTaskUseCase.execute(null, null));
    }

    @Test
    public void execute_throw_exception_when_title_is_blank() {
        final var taskRepository = new TaskRepositoryMock();
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository);

        assertThrows(IllegalArgumentException.class, () -> createTaskUseCase.execute("  ", null));
    }

    @Test
    public void execute_success() {
        final var taskRepository = new TaskRepositoryMock();
        final var createTaskUseCase = new CreateTaskUseCase(taskRepository);

        final var task = createTaskUseCase.execute("Test", "test description");
        assertEquals("Test", task.title());
        assertEquals("test description", task.description());
        assertEquals(TaskStatus.TODO, task.status());
    }
}