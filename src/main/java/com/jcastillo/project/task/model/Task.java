package com.jcastillo.project.task.model;

import java.util.Objects;

public class Task {
    private String id;
    private String title;
    private String description;
    private Boolean completed;

    public Task(String id, String title, String description, Boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id) && Objects.equals(title, task.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title);
    }

    @Override
    public String toString() {
        return """
           [TASK #%s]
           Title:       %s
           Description: %s
           Status:      %s
           -------------------
           """.formatted(id, title, description, completed ? "✅ Done" : "⏳ Pending");
    }
}
