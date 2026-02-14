package ru.kpfu.itis.snetkov.entity;

public class PlantTag {
    private Long plantId;
    private Tag tag;

    public PlantTag(Long plantId, Tag tag) {
        this.plantId = plantId;
        this.tag = tag;
    }

    public Long getPlantId() {
        return plantId;
    }

    public void setPlantId(Long plantId) {
        this.plantId = plantId;
    }

    public Tag getTag() {
        return tag;
    }

    public void setTag(Tag tag) {
        this.tag = tag;
    }
}
