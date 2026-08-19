package com.todo.controller;

import com.todo.TaskStatus;
import com.todo.dto.CreateTaskRequest;
import com.todo.dto.TaskResponse;
import com.todo.in.task.CompleteTaskUseCase;
import com.todo.in.task.CreateTaskUseCase;
import com.todo.in.task.DeleteTaskUseCase;
import com.todo.in.task.GetTaskUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final GetTaskUseCase getTaskUseCase;
    private final CompleteTaskUseCase completeTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(final CreateTaskUseCase createTaskUseCase, final GetTaskUseCase getTaskUseCase, final CompleteTaskUseCase completeTaskUseCase, final DeleteTaskUseCase deleteTaskUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.completeTaskUseCase = completeTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> addTask(@RequestBody CreateTaskRequest createTaskRequest) {
        final var task = createTaskUseCase.execute(createTaskRequest.title(), createTaskRequest.description(), createTaskRequest.project());

        final var response = new TaskResponse(
                task.uuid(),
                task.title(),
                task.description(),
                task.created(),
                task.status().name());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(@RequestParam(value = "status", required = false) final TaskStatus status) {
        final var tasks = getTaskUseCase.execute(status);
        final var response = tasks.stream()
                .map(task -> new TaskResponse(task.uuid(), task.title(), task.description(), task.created(), task.status().name()))
                .toList();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> completeTask(@PathVariable(value = "id") UUID id) {
        final var task = completeTaskUseCase.execute(id);
        final var response = new TaskResponse(task.uuid(), task.title(), task.description(), task.created(), task.status().name());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteTask(@PathVariable(value = "id") UUID uuid) {
        deleteTaskUseCase.execute(uuid);
        return ResponseEntity.noContent().build();
    }
}
