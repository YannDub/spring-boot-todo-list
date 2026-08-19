package com.todo.out;

import com.todo.Task;
import com.todo.TaskStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {

    Task save(Task task);
    Optional<Task> findById(UUID uuid);
    List<Task> findByStatus(TaskStatus taskStatus);
    List<Task> findAll();
    void deleteById(UUID uuid);
    void deleteByProjectId(UUID uuid);
}
