package com.todo.in.category;

import com.todo.Category;
import com.todo.out.CategoryRepository;

import java.util.UUID;

public class DeleteCategoryUseCase {

    private final CategoryRepository categoryRepository;

    public DeleteCategoryUseCase(final CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public void execute(final UUID categoryId) {
        final var isDeletable = categoryRepository.findById(categoryId)
                .filter(Category::deletable)
                .isPresent();

        if (!isDeletable) {
            return;
        }

        categoryRepository.deleteById(categoryId);
    }
}
