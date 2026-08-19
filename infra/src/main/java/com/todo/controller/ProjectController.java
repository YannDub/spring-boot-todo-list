package com.todo.controller;

import com.todo.Project;
import com.todo.dto.CreateProjectRequest;
import com.todo.dto.ProjectResponse;
import com.todo.dto.TaskResponse;
import com.todo.in.project.CreateProjectUseCase;
import com.todo.in.project.DeleteProjectUseCase;
import com.todo.in.project.GetProjectUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final CreateProjectUseCase createProjectUseCase;
    private final GetProjectUseCase getProjectUseCase;
    private final DeleteProjectUseCase deleteProjectUseCase;

    public ProjectController(final CreateProjectUseCase createProjectUseCase,
                             final GetProjectUseCase getProjectUseCase,
                             final DeleteProjectUseCase deleteProjectUseCase) {
        this.createProjectUseCase = createProjectUseCase;
        this.getProjectUseCase = getProjectUseCase;
        this.deleteProjectUseCase = deleteProjectUseCase;
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody CreateProjectRequest request) {
        final var project = createProjectUseCase.execute(request.title(), request.description());
        final var body = buildProjectResponse(project);

        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProject(@PathVariable(name = "id") UUID id) {
        final var project = getProjectUseCase.execute(id);
        final var body = buildProjectResponse(project);
        return ResponseEntity.ok(body);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getProject() {
        final var projects = getProjectUseCase.execute();
        final var body = projects.stream()
                .map(this::buildProjectResponse)
                .toList();
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteProject(@PathVariable(name = "id") UUID id) {
        deleteProjectUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    private ProjectResponse buildProjectResponse(final Project project) {
        final var tasks = project.tasks()
                .stream()
                .map(task -> new TaskResponse(task.uuid(), task.title(), task.description(), task.created(), task.status().name()))
                .toList();
        return new ProjectResponse(project.uuid(), project.title(), project.description(), tasks);
    }
}
