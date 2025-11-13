package org.mavensample;

public class Task {
    private static int counter = 0;
    private final int id;
    private final String description;
    private boolean completed;
    public Task(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description must not be empty.");
        }
        this.id = ++counter;
        this.description = description;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        if (completed) {
            throw new IllegalStateException("Task is already marked as completed.");
        }
        this.completed = true;
    }
}

