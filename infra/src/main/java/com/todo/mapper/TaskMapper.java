package com.todo.mapper;

import com.todo.Task;
import com.todo.entity.CategoryEntity;
import com.todo.entity.ProjectEntity;
import com.todo.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toDomain(final TaskEntity taskEntity) {
        return new Task(
                taskEntity.getId(),
                taskEntity.getProject().getId(),
                taskEntity.getCategory().getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getCreatedAt());
    }

    public TaskEntity fromDomain(final Task task, final CategoryEntity category, final ProjectEntity project) {
        return new TaskEntity(
                task.uuid(),
                task.title(),
                task.description(),
                task.created(),
                project,
                category
        );
    }
}
