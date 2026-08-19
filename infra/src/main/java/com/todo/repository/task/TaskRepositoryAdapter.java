package com.todo.repository.task;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.mapper.TaskMapper;
import com.todo.out.TaskRepository;
import com.todo.repository.project.SpringDataProjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class TaskRepositoryAdapter implements TaskRepository {

    private final SpringDataTaskRepository taskRepository;
    private final SpringDataProjectRepository projectRepository;
    private final TaskMapper taskMapper;

    public TaskRepositoryAdapter(final SpringDataTaskRepository taskRepository, final SpringDataProjectRepository projectRepository, final TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public Task save(final Task task) {
        final var project = projectRepository.findById(task.projectId())
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));
        final var taskEntity = taskMapper.fromDomain(task, project);
        final var savedTask = taskRepository.save(taskEntity);

        return taskMapper.toDomain(savedTask);
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return taskRepository.findById(uuid)
                .map(taskMapper::toDomain);
    }

    @Override
    public List<Task> findByStatus(final TaskStatus taskStatus) {
        final var name = taskStatus.name();
        final var taskEntities = taskRepository.findByStatus(name);

        return taskEntities
                .stream()
                .map(taskMapper::toDomain)
                .toList();
    }

    @Override
    public List<Task> findAll() {
        final var taskEntities = taskRepository.findAll();

        return taskEntities
                .stream()
                .map(taskMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(final UUID uuid) {
        taskRepository.deleteById(uuid);
    }

    @Override
    public void deleteByProjectId(final UUID uuid) {
        taskRepository.deleteByProjectId(uuid);
    }
}
