package com.todo.repository.task;

import com.todo.entity.CategoryEntity;
import com.todo.entity.ProjectEntity;
import com.todo.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataTaskRepository extends JpaRepository<TaskEntity, UUID> {
    List<TaskEntity> findByCategory(final CategoryEntity category);
    void deleteByProjectId(final UUID projectId);
    List<TaskEntity> findByProject(final ProjectEntity projectEntity);
}
