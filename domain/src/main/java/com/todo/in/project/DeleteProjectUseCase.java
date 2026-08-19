package com.todo.in.project;

import com.todo.out.ProjectRepository;

import java.util.UUID;

public class DeleteProjectUseCase {

    private final ProjectRepository projectRepository;

    public DeleteProjectUseCase(final ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void execute(final UUID uuid) {
        projectRepository.deleteById(uuid);
    }
}
