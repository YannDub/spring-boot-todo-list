package com.todo.in;

import com.todo.Project;
import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.out.TaskRepository;

import java.util.*;

public class TaskRepositoryMock implements TaskRepository {

    private final Task task;
    private final Project project;

    public TaskRepositoryMock(final Task task, final Project project) {
        this.task = task;
        this.project = project;
    }

    @Override
    public Task save(final Task task) {
        return new Task(UUID.randomUUID(), project.uuid(), task.title(), task.description(), task.created(), task.status());
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return Optional.ofNullable(task);
    }

    @Override
    public List<Task> findByStatus(final TaskStatus taskStatus) {
        return List.of(task);
    }

    @Override
    public List<Task> findAll() {
        return List.of(task);
    }

    @Override
    public void deleteById(final UUID uuid) {

    }

    @Override
    public void deleteByProjectId(final UUID uuid) {

    }
}
