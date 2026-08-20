package com.todo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record Category(UUID id, UUID projectId, String name, List<Task> tasks, boolean deletable) {

    public Category removeTask(final Task task) {
        final var newTasks = tasks.stream()
                .filter(currentTask -> !currentTask.equals(task))
                .toList();

        return new Category(id, projectId, name, newTasks, deletable);
    }

    public Category addTask(final Task task) {
        final var newTasks = new ArrayList<>(tasks);
        newTasks.add(task);
        return new Category(id, projectId, name, newTasks, deletable);
    }
}
