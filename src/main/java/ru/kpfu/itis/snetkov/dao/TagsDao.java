package ru.kpfu.itis.snetkov.dao;

import ru.kpfu.itis.snetkov.entity.Tag;

import java.util.List;

public interface TagsDao {
    List<Tag> findAll();
    Tag findById(Long id);
    Tag findByName(String name);
    List<Tag> findByPlantId(Long plantId);
    boolean save(Tag tag);
    void addTagToPlant(Long plantId, Long tagId);
    void removeTagFromPlant(Long plantId, Long tagId);
    boolean existsByName(String name);
}
