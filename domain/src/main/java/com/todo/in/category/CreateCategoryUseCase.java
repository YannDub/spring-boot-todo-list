package com.todo.in.category;

import com.todo.Category;
import com.todo.exception.ProjectNotFoundException;
import com.todo.out.CategoryRepository;
import com.todo.out.ProjectRepository;

import java.util.List;
import java.util.UUID;

public class CreateCategoryUseCase {

    private final CategoryRepository categoryRepository;
    private final ProjectRepository projectRepository;

    public CreateCategoryUseCase(final CategoryRepository categoryRepository, final ProjectRepository projectRepository) {
        this.categoryRepository = categoryRepository;
        this.projectRepository = projectRepository;
    }

    public Category execute(final String name, final UUID projectId, final boolean deletable) {
        final var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));

        final var category = new Category(UUID.randomUUID(), project.uuid(), name, List.of(), deletable);
        return categoryRepository.save(category);
    }
}
