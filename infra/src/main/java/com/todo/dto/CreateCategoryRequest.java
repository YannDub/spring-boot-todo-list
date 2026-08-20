package com.todo.dto;

import java.util.UUID;

public record CreateCategoryRequest(String name, UUID project) {
}
