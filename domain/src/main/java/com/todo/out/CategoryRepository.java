package com.todo.out;

import com.todo.Category;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository {
    Category save(final Category category);
    Optional<Category> findById(final UUID uuid);
    void deleteById(UUID categoryId);
}
