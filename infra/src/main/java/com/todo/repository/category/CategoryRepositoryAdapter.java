package com.todo.repository.category;

import com.todo.Category;
import com.todo.entity.CategoryEntity;
import com.todo.exception.ProjectNotFoundException;
import com.todo.mapper.CategoryMapper;
import com.todo.out.CategoryRepository;
import com.todo.repository.project.SpringDataProjectRepository;
import com.todo.repository.task.SpringDataTaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class CategoryRepositoryAdapter implements CategoryRepository {
    private final SpringDataCategoryRepository categoryRepository;
    private final SpringDataProjectRepository projectRepository;
    private final SpringDataTaskRepository taskRepository;
    private final CategoryMapper categoryMapper;

    public CategoryRepositoryAdapter(final SpringDataCategoryRepository categoryRepository,
                                     final SpringDataProjectRepository projectRepository,
                                     final SpringDataTaskRepository taskRepository,
                                     final CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public Category save(final Category category) {
        final var projectEntity = projectRepository.findById(category.projectId())
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));

        final var categoryEntity = categoryMapper.fromDomain(category, projectEntity);
        final var savedCategory = categoryRepository.save(categoryEntity);
        return fromEntity(savedCategory);
    }

    @Override
    public Optional<Category> findById(final UUID uuid) {
        return categoryRepository.findById(uuid)
                .map(this::fromEntity);
    }

    @Transactional
    @Override
    public void deleteById(final UUID categoryId) {
        taskRepository.deleteByCategoryId(categoryId);
        categoryRepository.deleteById(categoryId);
    }

    private Category fromEntity(final CategoryEntity categoryEntity) {
        final var taskEntities = taskRepository.findByCategory(categoryEntity);
        return categoryMapper.toDomain(categoryEntity, taskEntities);
    }
}
