package com.todo.dto;

import java.util.List;
import java.util.UUID;

public record ProjectResponse(UUID id, String title, String description, List<CategoryResponse> categories) {
}
