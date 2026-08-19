package com.todo.mapper;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.entity.ProjectEntity;
import com.todo.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toDomain(final TaskEntity taskEntity) {
        return new Task(
                taskEntity.getId(),
                taskEntity.getProject().getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getCreatedAt(),
                TaskStatus.valueOf(taskEntity.getStatus()));
    }

    public TaskEntity fromDomain(final Task task, final ProjectEntity project) {
        return new TaskEntity(
                task.uuid(),
                task.title(),
                task.description(),
                task.status().name(),
                task.created(),
                project
        );
    }
}
