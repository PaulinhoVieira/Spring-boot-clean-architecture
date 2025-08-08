package code.clean.exemplo.domain.model;

import java.time.LocalDate;

public class Task {
    private Long id;
    private Long userId;
    private String description;
    private boolean completed;
    private LocalDate createdAt;

    public Task(Long id, Long userId, String description, boolean completed, LocalDate createdAt) {
        this.id = id;
        this.userId = userId;
        this.description = description;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public boolean isExpired() {
        return !completed && createdAt.isBefore(LocalDate.now().minusDays(7));
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        this.completed = true;
    }
}