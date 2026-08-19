package com.todo.in.project;

import com.todo.Project;
import com.todo.exception.ProjectNotFoundException;
import com.todo.out.ProjectRepository;

import java.util.List;
import java.util.UUID;

public class GetProjectUseCase {

    private final ProjectRepository projectRepository;

    public GetProjectUseCase(final ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project execute(final UUID uuid) {
        if (uuid == null) {
            throw new ProjectNotFoundException("Project not found");
        }

        return projectRepository.findById(uuid)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
    }

    public List<Project> execute() {
        return projectRepository.findAll();
    }
}
