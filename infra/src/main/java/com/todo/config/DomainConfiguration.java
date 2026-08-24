package com.todo.config;

import com.todo.in.category.CreateCategoryUseCase;
import com.todo.in.category.DeleteCategoryUseCase;
import com.todo.in.project.CreateProjectUseCase;
import com.todo.in.project.DeleteProjectUseCase;
import com.todo.in.project.GetProjectUseCase;
import com.todo.in.task.UpdateCategoryTaskUseCase;
import com.todo.in.task.CreateTaskUseCase;
import com.todo.in.task.DeleteTaskUseCase;
import com.todo.in.task.GetTaskUseCase;
import com.todo.out.CategoryRepository;
import com.todo.out.ProjectRepository;
import com.todo.out.TaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfiguration {

    @Bean
    public CreateTaskUseCase createTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        return new CreateTaskUseCase(taskRepository, categoryRepository);
    }

    @Bean
    public GetTaskUseCase getTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        return new GetTaskUseCase(taskRepository, categoryRepository);
    }

    @Bean
    public UpdateCategoryTaskUseCase updateCategoryTaskUseCase(final TaskRepository taskRepository, final CategoryRepository categoryRepository) {
        return new UpdateCategoryTaskUseCase(taskRepository, categoryRepository);
    }

    @Bean
    public DeleteTaskUseCase deleteTaskUseCase(final TaskRepository taskRepository) {
        return new DeleteTaskUseCase(taskRepository);
    }

    @Bean
    public CreateProjectUseCase createProjectUseCase(final ProjectRepository projectRepository) {
        return new CreateProjectUseCase(projectRepository);
    }

    @Bean
    public GetProjectUseCase getProjectUseCase(final ProjectRepository projectRepository) {
        return new GetProjectUseCase(projectRepository);
    }

    @Bean
    public DeleteProjectUseCase deleteProjectUseCase(final ProjectRepository projectRepository) {
        return new DeleteProjectUseCase(projectRepository);
    }

    @Bean
    public CreateCategoryUseCase createCategoryUseCase(final CategoryRepository categoryRepository, final ProjectRepository projectRepository) {
        return new CreateCategoryUseCase(categoryRepository, projectRepository);
    }

    @Bean
    public DeleteCategoryUseCase deleteCategoryUseCase(final CategoryRepository categoryRepository) {
        return new DeleteCategoryUseCase(categoryRepository);
    }
}
