package com.todo.in.project;

import com.todo.Project;
import com.todo.out.ProjectRepository;

import java.util.List;

public class CreateProjectUseCase {

    private final ProjectRepository projectRepository;

    public CreateProjectUseCase(final ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project execute(final String title, final String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is null or empty");
        }

        final var project = new Project(null, title, description, List.of());

        return projectRepository.save(project);
    }
}
