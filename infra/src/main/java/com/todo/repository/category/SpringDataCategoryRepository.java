package com.todo.repository.category;

import com.todo.entity.CategoryEntity;
import com.todo.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataCategoryRepository extends JpaRepository<CategoryEntity, UUID> {
    List<CategoryEntity> findByProject(final ProjectEntity projectEntity);
    void deleteByProjectId(UUID projectId);
}
