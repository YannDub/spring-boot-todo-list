package com.todo.in.task;

import com.todo.Task;
import com.todo.TaskStatus;
import com.todo.out.TaskRepository;

import java.util.List;

public class GetTaskUseCase {

    private final TaskRepository taskRepository;

    public GetTaskUseCase(final TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> execute(final TaskStatus taskStatus) {
        if (taskStatus == null) {
            return taskRepository.findAll();
        }
        return taskRepository.findByStatus(taskStatus);
    }
}
