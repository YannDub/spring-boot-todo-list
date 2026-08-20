package com.todo;

import java.util.List;
import java.util.UUID;

public record Project(UUID uuid, String title, String description, List<Category> categories) {
}
