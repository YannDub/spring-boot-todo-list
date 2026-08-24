package com.todo.in;

import com.todo.Category;
import com.todo.Project;
import com.todo.Task;
import com.todo.out.TaskRepository;

import java.util.*;

public class TaskRepositoryMock implements TaskRepository {

    private final Task task;
    private final Category category;

    public TaskRepositoryMock(final Task task, final Category category) {
        this.task = task;
        this.category = category;
    }

    @Override
    public Task save(final Task task) {
        return new Task(UUID.randomUUID(), UUID.randomUUID(), category.id(), task.title(), task.description(), task.created());
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return Optional.ofNullable(task);
    }

    @Override
    public List<Task> findByCategory(final Category category) {
        return List.of(task);
    }

    @Override
    public List<Task> findAll() {
        return List.of(task);
    }

    @Override
    public void deleteById(final UUID uuid) {
        // Do nothing
    }

    @Override
    public void deleteAllById(final List<UUID> tasks) {

    }

}
