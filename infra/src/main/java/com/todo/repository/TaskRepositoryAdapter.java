package com.todo.repository;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.entity.TaskEntity;
import com.todo.out.TaskRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class TaskRepositoryAdapter implements TaskRepository {

    private final SpringDataTaskRepository taskRepository;

    public TaskRepositoryAdapter(final SpringDataTaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task save(final Task task) {
        final var taskEntity = fromTask(task);

        final var savedTask = taskRepository.save(taskEntity);

        return toDomain(savedTask);
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return taskRepository.findById(uuid)
                .map(TaskRepositoryAdapter::toDomain);
    }

    @Override
    public List<Task> findByStatus(final TaskStatus taskStatus) {
        final var name = taskStatus.name();
        final var taskEntities = taskRepository.findByStatus(name);

        return taskEntities
                .stream()
                .map(TaskRepositoryAdapter::toDomain)
                .toList();
    }

    @Override
    public List<Task> findAll() {
        final var taskEntities = taskRepository.findAll();

        return taskEntities
                .stream()
                .map(TaskRepositoryAdapter::toDomain)
                .toList();
    }

    @Override
    public void deleteById(final UUID uuid) {
        taskRepository.deleteById(uuid);
    }

    private static TaskEntity fromTask(final Task task) {
        return new TaskEntity(
                task.uuid(),
                task.title(),
                task.description(),
                task.status().name(),
                task.created()
        );
    }

    private static @NonNull Task toDomain(final TaskEntity savedTask) {
        return new Task(
                savedTask.getId(),
                savedTask.getTitle(),
                savedTask.getDescription(),
                savedTask.getCreatedAt(),
                TaskStatus.valueOf(savedTask.getStatus())
        );
    }
}
