package ru.kpfu.itis.snetkov.dto;

public class PlantTestDto {
    private Long id;
    private String name;
    private String imageUrl;
    private int dangerLevel;

    public PlantTestDto(Long id, String name, String imageUrl, int dangerLevel) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.dangerLevel = dangerLevel;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getDangerLevel() {
        return dangerLevel;
    }

    public void setDangerLevel(int dangerLevel) {
        this.dangerLevel = dangerLevel;
    }
}
