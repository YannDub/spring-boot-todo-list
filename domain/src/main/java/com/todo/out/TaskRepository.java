package com.todo.out;

import com.todo.Category;
import com.todo.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepository {

    Task save(Task task);
    Optional<Task> findById(UUID uuid);
    List<Task> findByCategory(Category category);
    List<Task> findAll();
    void deleteById(UUID uuid);
    void deleteAllById(List<UUID> tasks);
}
