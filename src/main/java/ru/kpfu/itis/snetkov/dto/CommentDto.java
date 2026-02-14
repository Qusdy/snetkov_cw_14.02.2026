package ru.kpfu.itis.snetkov.dto;

import java.time.LocalDateTime;

public class CommentDto {
    private Long id;
    private String username;
    private Long userId;
    private Long plantId;
    private String text;
    private LocalDateTime created_at;

    public CommentDto(Long id, String username, Long userId, Long plantId, String text, LocalDateTime created_at) {
        this.id = id;
        this.username = username;
        this.userId = userId;
        this.plantId = plantId;
        this.text = text;
        this.created_at = created_at;
    }

    public CommentDto(Long userId, Long plantId, String text) {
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

    public Long getUserId() {
        return userId;
    }

    public Long getPlantId() {
        return plantId;
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }
}
