package com.helpvictory.modules.hello.model;

import java.time.LocalDateTime;

public class Hello {
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
