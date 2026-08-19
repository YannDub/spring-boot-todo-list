package com.todo.repository.project;

import com.todo.Project;
import com.todo.entity.ProjectEntity;
import com.todo.mapper.ProjectMapper;
import com.todo.mapper.TaskMapper;
import com.todo.out.ProjectRepository;
import com.todo.repository.task.SpringDataTaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ProjectRepositoryAdapter implements ProjectRepository {

    private final SpringDataProjectRepository projectRepository;
    private final SpringDataTaskRepository taskRepository;
    private final ProjectMapper projectMapper;
    private final TaskMapper taskMapper;

    public ProjectRepositoryAdapter(final SpringDataProjectRepository projectRepository,
                                    final SpringDataTaskRepository taskRepository,
                                    final ProjectMapper projectMapper,
                                    final TaskMapper taskMapper) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.projectMapper = projectMapper;
        this.taskMapper = taskMapper;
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
        final var tasks = taskRepository.findByProject(projectEntity)
                .stream()
                .map(taskMapper::toDomain)
                .toList();
        return projectMapper.toDomain(projectEntity, tasks);
    }

    @Transactional
    @Override
    public void deleteById(final UUID uuid) {
        taskRepository.deleteByProjectId(uuid);
        projectRepository.deleteById(uuid);
    }
}
