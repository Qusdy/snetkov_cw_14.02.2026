package ru.kpfu.itis.snetkov.entity;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Comment {
    private Long id;
    private String username;
    private Long userId;
    private Long plantId;
    private String text;
    private LocalDateTime created_at;

    public Comment(Long id, String username, Long userId, Long plantId, String text, Timestamp created_at) {
        this.id = id;
        this.username = username;
        this.userId = userId;
        this.plantId = plantId;
        this.text = text;
        this.created_at = created_at.toLocalDateTime();
    }

    public Comment(Long id, String username, Long userId, Long plantId, String text, LocalDateTime created_at) {
        this.id = id;
        this.username = username;
        this.userId = userId;
        this.plantId = plantId;
        this.text = text;
        this.created_at = created_at;
    }

    public Comment(Long userId, Long plantId, String text) {
        this.userId = userId;
        this.plantId = plantId;
        this.text = text;
    }

    public String getUsername() {
        return username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getPlantId() {
        return plantId;
    }

    public void setPlantId(Long plantId) {
        this.plantId = plantId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }
}
