package com.todo.in.task;

import com.todo.out.TaskRepository;

import java.util.UUID;

public class DeleteTaskUseCase {

    final TaskRepository taskRepository;

    public DeleteTaskUseCase(final TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void execute(final UUID uuid) {
        taskRepository.deleteById(uuid);
    }
}
