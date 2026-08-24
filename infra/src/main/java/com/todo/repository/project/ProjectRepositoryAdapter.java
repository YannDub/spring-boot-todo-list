package com.todo.repository.project;

import com.todo.Project;
import com.todo.entity.ProjectEntity;
import com.todo.entity.TaskEntity;
import com.todo.mapper.CategoryMapper;
import com.todo.mapper.ProjectMapper;
import com.todo.out.ProjectRepository;
import com.todo.repository.category.SpringDataCategoryRepository;
import com.todo.repository.task.SpringDataTaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProjectRepositoryAdapter implements ProjectRepository {

    private final SpringDataProjectRepository projectRepository;
    private final SpringDataCategoryRepository categoryRepository;
    private final SpringDataTaskRepository taskRepository;
    private final ProjectMapper projectMapper;
    private final CategoryMapper categoryMapper;

    public ProjectRepositoryAdapter(final SpringDataProjectRepository projectRepository,
                                    final SpringDataCategoryRepository categoryRepository,
                                    final SpringDataTaskRepository taskRepository,
                                    final ProjectMapper projectMapper,
                                    final CategoryMapper categoryMapper) {
        this.projectRepository = projectRepository;
        this.categoryRepository = categoryRepository;
        this.taskRepository = taskRepository;
        this.projectMapper = projectMapper;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public Project save(final Project project) {
        final var projectEntity = projectMapper.fromDomain(project);
        final var savedEntity = projectRepository.save(projectEntity);

        return toProject(savedEntity);
    }

    @Override
    public Optional<Project> findById(final UUID uuid) {
        return projectRepository.findById(uuid)
                .map(this::toProject);
    }

    @Override
    public List<Project> findAll() {
        return projectRepository.findAll()
                .stream()
                .map(this::toProject)
                .toList();
    }

    private Project toProject(final ProjectEntity projectEntity) {
        final var categories = categoryRepository.findByProject(projectEntity)
                .stream()
                .map(category -> {
                    final var tasks = taskRepository.findByCategory(category);
                    return categoryMapper.toDomain(category, tasks);
                })
                .toList();
        return projectMapper.toDomain(projectEntity, categories);
    }

    @Transactional
    @Override
    public void deleteById(final UUID uuid) {
        taskRepository.deleteByProjectId(uuid);
        categoryRepository.deleteByProjectId(uuid);
        projectRepository.deleteById(uuid);
    }
}
