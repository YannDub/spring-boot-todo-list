package com.todo.mapper;

import com.todo.Project;
import com.todo.Task;
import com.todo.entity.ProjectEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProjectMapper {

    public Project toDomain(final ProjectEntity projectEntity, final List<Task> tasks) {
        return new Project(projectEntity.getId(), projectEntity.getTitle(), projectEntity.getDescription(), tasks);
    }

    public ProjectEntity fromDomain(final Project project) {
        return new ProjectEntity(
                project.uuid(),
                project.title(),
                project.description()
        );
    }
}
