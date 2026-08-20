package com.todo.in;

import com.todo.Project;
import com.todo.out.ProjectRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public record ProjectRepositoryMock(Project project) implements ProjectRepository {

    @Override
    public Project save(final Project project) {
        return project;
    }

    @Override
    public Optional<Project> findById(final UUID uuid) {
        return Optional.ofNullable(project);
    }

    @Override
    public List<Project> findAll() {
        return List.of(project);
    }

    @Override
    public void deleteById(final UUID uuid) {
        // Do nothing
    }
}
