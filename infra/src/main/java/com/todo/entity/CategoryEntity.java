package com.todo.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "categories")
public class CategoryEntity {
    @Id
    private UUID id;
    private String name;
    private boolean deletable;
    @ManyToOne(fetch = FetchType.LAZY)
    private ProjectEntity project;

    public CategoryEntity() {
    }

    public CategoryEntity(final UUID id, final String name, final boolean deletable, final ProjectEntity project) {
        this.id = id;
        this.name = name;
        this.deletable = deletable;
        this.project = project;
    }

    public UUID getId() {
        return id;
    }

    public void setId(final UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public ProjectEntity getProject() {
        return project;
    }

    public void setProject(final ProjectEntity project) {
        this.project = project;
    }

    public boolean isDeletable() {
        return deletable;
    }

    public void setDeletable(final boolean deletable) {
        this.deletable = deletable;
    }
}
