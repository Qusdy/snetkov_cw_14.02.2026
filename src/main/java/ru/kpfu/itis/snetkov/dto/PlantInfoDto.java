package ru.kpfu.itis.snetkov.dto;

import ru.kpfu.itis.snetkov.entity.Tag;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class PlantInfoDto {
    private Long id;
    private String name;
    private String category;
    private Integer dangerLevel;
    private String description;
    private String safetyInfo;
    private String imageUrl;
    private LocalDateTime createdAt;
    private List<Tag> tags;

    public PlantInfoDto(String name, String category, Integer dangerLevel, String description, String safetyInfo, String imageUrl) {
        this.name = name;
        this.category = category;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.safetyInfo = safetyInfo;
        this.imageUrl = imageUrl;
    }

    public PlantInfoDto(Long id, String name, String category, Integer dangerLevel, String description, String safetyInfo, String imageUrl, Timestamp createdAt) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.safetyInfo = safetyInfo;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt.toLocalDateTime();
    }

    public PlantInfoDto(Long id, String name, String category, Integer dangerLevel, String description, String safetyInfo, String imageUrl, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.dangerLevel = dangerLevel;
        this.description = description;
        this.safetyInfo = safetyInfo;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setPlantTags(List<Tag> tags) {
        this.tags = tags;
    }

    public Long getId() {
        return id;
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
