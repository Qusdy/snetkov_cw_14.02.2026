package ru.kpfu.itis.snetkov.entity;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Plant {
    private Long id;
    private String name;
    private String category;
    private Integer dangerLevel;
    private String description;
    private String safetyInfo;
    private String imageUrl;
    private LocalDateTime createdAt;

    public Plant(String name, String category, Integer dangerLevel, String description, String safetyInfo, String imageUrl) {
        this.name = name;
        this.category = category;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.safetyInfo = safetyInfo;
        this.imageUrl = imageUrl;
    }

    public Plant(Long id, String name, String category, Integer dangerLevel, String description, String safetyInfo, String imageUrl, Timestamp createdAt) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.safetyInfo = safetyInfo;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt.toLocalDateTime();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public Integer getDangerLevel() {
        return dangerLevel;
    }

    public String getDescription() {
        return description;
    }

    public String getSafetyInfo() {
        return safetyInfo;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDangerLevel(Integer dangerLevel) {
        this.dangerLevel = dangerLevel;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSafetyInfo(String safetyInfo) {
        this.safetyInfo = safetyInfo;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
