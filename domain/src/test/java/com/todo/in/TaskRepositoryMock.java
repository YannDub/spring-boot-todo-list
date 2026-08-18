package com.todo.in;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.out.TaskRepository;

import java.util.*;

public class TaskRepositoryMock implements TaskRepository {

    private final Map<UUID, Task> tasks = new HashMap<>();

    public TaskRepositoryMock() {
    }

    @Override
    public Task save(final Task task) {
        final var newTask = new Task(UUID.randomUUID(), task.title(), task.description(), task.created(), task.status());
        tasks.put(newTask.uuid(), newTask);
        return newTask;
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return Optional.ofNullable(tasks.get(uuid));
    }

    @Override
    public List<Task> findByStatus(final TaskStatus taskStatus) {
        return tasks.values()
                .stream()
                .filter(task -> task.status() == taskStatus)
                .toList();
    }

    @Override
    public List<Task> findAll() {
        return tasks.values()
                .stream()
                .toList();
    }

    @Override
    public void deleteById(final UUID uuid) {
        tasks.remove(uuid);
    }
}
