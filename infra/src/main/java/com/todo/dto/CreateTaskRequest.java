package com.todo.dto;

import java.util.UUID;

public record CreateTaskRequest(String title, String description, UUID category) {
}
