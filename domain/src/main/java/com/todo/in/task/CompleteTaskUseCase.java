package com.todo.in.task;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.exception.TaskAlreadyCompleteException;
import com.todo.exception.TaskNotFoundException;
import com.todo.out.TaskRepository;

import java.util.UUID;

public class CompleteTaskUseCase {

    private final TaskRepository taskRepository;

    public CompleteTaskUseCase(final TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task execute(final UUID uuid) {
        final var task = taskRepository.findById(uuid)
                .orElseThrow(() -> new TaskNotFoundException("No such task"));

        if (task.status() == TaskStatus.DONE) {
            throw new TaskAlreadyCompleteException("Task already complete");
        }

        final var updatedTask = task.complete();
        return taskRepository.save(updatedTask);
    }
}
