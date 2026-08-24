package com.todo.repository.task;

import com.todo.Category;
import com.todo.Task;
import com.todo.exception.CategoryNotFoundException;
import com.todo.exception.ProjectNotFoundException;
import com.todo.mapper.CategoryMapper;
import com.todo.mapper.TaskMapper;
import com.todo.out.TaskRepository;
import com.todo.repository.category.SpringDataCategoryRepository;
import com.todo.repository.project.SpringDataProjectRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class TaskRepositoryAdapter implements TaskRepository {

    private final SpringDataTaskRepository taskRepository;
    private final SpringDataCategoryRepository categoryRepository;
    private final SpringDataProjectRepository projectRepository;
    private final TaskMapper taskMapper;
    private final CategoryMapper categoryMapper;

    public TaskRepositoryAdapter(final SpringDataTaskRepository taskRepository,
                                 final SpringDataCategoryRepository categoryRepository,
                                 final SpringDataProjectRepository projectRepository,
                                 final TaskMapper taskMapper,
                                 final CategoryMapper categoryMapper) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
        this.projectRepository = projectRepository;
        this.taskMapper = taskMapper;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public Task save(final Task task) {
        final var category = categoryRepository.findById(task.categoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));
        final var project = projectRepository.findById(task.projectId())
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        final var taskEntity = taskMapper.fromDomain(task, category, project);
        final var savedTask = taskRepository.save(taskEntity);

        return taskMapper.toDomain(savedTask);
    }

    @Override
    public Optional<Task> findById(final UUID uuid) {
        return taskRepository.findById(uuid)
                .map(taskMapper::toDomain);
    }

    @Override
    public List<Task> findByCategory(final Category category) {
        final var projectEntity = projectRepository.findById(category.projectId())
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
        final var categoryEntity = categoryMapper.fromDomain(category, projectEntity);
        final var taskEntities = taskRepository.findByCategory(categoryEntity);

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
    public void deleteAllById(final List<UUID> tasks) {
        taskRepository.deleteAllById(tasks);
    }

}
