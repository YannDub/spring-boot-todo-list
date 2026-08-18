package com.todo.config;

import com.todo.in.CompleteTaskUseCase;
import com.todo.in.CreateTaskUseCase;
import com.todo.in.DeleteTaskUseCase;
import com.todo.in.GetTaskUseCase;
import com.todo.out.TaskRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfiguration {

    @Bean
    public CreateTaskUseCase createTaskUseCase(final TaskRepository taskRepository) {
        return new CreateTaskUseCase(taskRepository);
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
}
