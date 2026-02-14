package ru.kpfu.itis.snetkov.dto;

import ru.kpfu.itis.snetkov.entity.Tag;

import java.util.List;

public class PlantCardDto {
    private Long id;
    private String name;
    private int dangerLevel;
    private List<Tag> tags;

    public PlantCardDto(Long id, String name, int dangerLevel) {
        this.id = id;
        this.name = name;
        this.dangerLevel = dangerLevel;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getDangerLevel() {
        return dangerLevel;
    }

    public void setDangerLevel(int dangerLevel) {
        this.dangerLevel = dangerLevel;
    }
}
