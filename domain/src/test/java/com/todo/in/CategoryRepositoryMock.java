package com.todo.in;

import com.todo.Category;
import com.todo.out.CategoryRepository;

import java.util.Optional;
import java.util.UUID;

public class CategoryRepositoryMock implements CategoryRepository {
    final Category category;

    public CategoryRepositoryMock(final Category category) {
        this.category = category;
    }

    @Override
    public Category save(final Category category) {
        return category;
    }

    @Override
    public Optional<Category> findById(final UUID uuid) {
        return Optional.ofNullable(category);
    }

    @Override
    public void deleteById(final UUID categoryId) {

    }
}
