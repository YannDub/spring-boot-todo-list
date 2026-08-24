package com.todo.controller;

import com.todo.dto.CreateTaskRequest;
import com.todo.dto.TaskResponse;
import com.todo.in.task.UpdateCategoryTaskUseCase;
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
    private final UpdateCategoryTaskUseCase updateCategoryTaskUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;

    public TaskController(final CreateTaskUseCase createTaskUseCase, final GetTaskUseCase getTaskUseCase, final UpdateCategoryTaskUseCase updateCategoryTaskUseCase, final DeleteTaskUseCase deleteTaskUseCase) {
        this.createTaskUseCase = createTaskUseCase;
        this.getTaskUseCase = getTaskUseCase;
        this.updateCategoryTaskUseCase = updateCategoryTaskUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> addTask(@RequestBody CreateTaskRequest createTaskRequest) {
        final var task = createTaskUseCase.execute(createTaskRequest.title(), createTaskRequest.description(), createTaskRequest.category());
        final var response = TaskResponse.from(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(@RequestParam(value = "category", required = false) final UUID categoryId) {
        final var tasks = getTaskUseCase.execute(categoryId);
        final var response = tasks.stream()
                .map(TaskResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> completeTask(@PathVariable(value = "id") UUID id) {
        final var task = updateCategoryTaskUseCase.execute(id);
        final var response = TaskResponse.from(task);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteTask(@PathVariable(value = "id") UUID uuid) {
        deleteTaskUseCase.execute(uuid);
        return ResponseEntity.noContent().build();
    }
}
