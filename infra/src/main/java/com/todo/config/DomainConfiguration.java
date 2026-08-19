package com.todo.config;

import com.todo.in.project.CreateProjectUseCase;
import com.todo.in.project.DeleteProjectUseCase;
import com.todo.in.project.GetProjectUseCase;
import com.todo.in.task.CompleteTaskUseCase;
import com.todo.in.task.CreateTaskUseCase;
import com.todo.in.task.DeleteTaskUseCase;
import com.todo.in.task.GetTaskUseCase;
import com.todo.out.ProjectRepository;
import com.todo.out.TaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfiguration {

    @Bean
    public CreateTaskUseCase createTaskUseCase(final TaskRepository taskRepository, final ProjectRepository projectRepository) {
        return new CreateTaskUseCase(taskRepository, projectRepository);
    }

    @Bean
    public GetTaskUseCase getTaskUseCase(final TaskRepository taskRepository) {
        return new GetTaskUseCase(taskRepository);
    }

    @Bean
    public CompleteTaskUseCase completeTaskUseCase(final TaskRepository taskRepository) {
        return new CompleteTaskUseCase(taskRepository);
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
}
