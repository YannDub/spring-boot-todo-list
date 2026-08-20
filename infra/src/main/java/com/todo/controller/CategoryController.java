package com.todo.controller;

import com.todo.dto.CategoryResponse;
import com.todo.dto.CreateCategoryRequest;
import com.todo.in.category.CreateCategoryUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CreateCategoryUseCase createCategoryUseCase;

    public CategoryController(final CreateCategoryUseCase createCategoryUseCase) {
        this.createCategoryUseCase = createCategoryUseCase;
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody final CreateCategoryRequest request) {
        final var category = createCategoryUseCase.execute(request.name(), request.project(), true);
        final var response = CategoryResponse.from(category);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
