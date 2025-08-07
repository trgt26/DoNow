package com.example.todobackend.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
@Schema(description = "Todo entity representing a task")
public class Todo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @Schema(description = "Unique identifier for the todo", example = "1")
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    @Schema(description = "Title of the todo", example = "Buy groceries", required = true)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    @Schema(description = "Optional description of the todo", example = "Milk, bread, eggs, and vegetables")
    private String description;
    
    @Column(nullable = false)
    @Schema(description = "Completion status of the todo", example = "false")
    private boolean completed = false;
    
    @Column(name = "created_at", nullable = false)
    @Schema(description = "Timestamp when the todo was created", example = "2025-08-07T10:17:47.880746")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    @Schema(description = "Timestamp when the todo was last updated", example = "2025-08-07T10:18:15.970192")
    private LocalDateTime updatedAt;
    
    public Todo() {
        this.createdAt = LocalDateTime.now();
    }
    
    public Todo(String title, String description) {
        this();
        this.title = title;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public boolean isCompleted() {
        return completed;
    }
    
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
} 