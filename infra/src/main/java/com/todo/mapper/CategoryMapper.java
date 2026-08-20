package com.todo.mapper;

import com.todo.Category;
import com.todo.entity.CategoryEntity;
import com.todo.entity.ProjectEntity;
import com.todo.entity.TaskEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryMapper {
    private final TaskMapper taskMapper;

    public CategoryMapper(final TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    public CategoryEntity fromDomain(final Category category, final ProjectEntity project) {
        return new CategoryEntity(
                category.id(),
                category.name(),
                category.deletable(),
                project
        );
    }

    public Category toDomain(final CategoryEntity category, final List<TaskEntity> tasks) {
        final var domainTasks = tasks.stream()
                .map(taskMapper::toDomain)
                .toList();
        return new Category(
                category.getId(),
                category.getProject().getId(),
                category.getName(),
                domainTasks,
                category.isDeletable()
        );
    }
}
