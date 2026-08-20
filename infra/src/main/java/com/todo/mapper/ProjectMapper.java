package com.todo.mapper;

import com.todo.Category;
import com.todo.Project;
import com.todo.entity.ProjectEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProjectMapper {

    public Project toDomain(final ProjectEntity projectEntity, final List<Category> categories) {
        return new Project(projectEntity.getId(), projectEntity.getTitle(), projectEntity.getDescription(), categories);
    }

    public ProjectEntity fromDomain(final Project project) {
        return new ProjectEntity(
                project.uuid(),
                project.title(),
                project.description()
        );
    }
}
