package ru.kpfu.itis.snetkov.service;

import ru.kpfu.itis.snetkov.entity.Tag;

import java.util.List;

public interface TagService {
    List<String> convert(String line);
    void addTagsToPlant(Long plantId, List<String> tagNames);
    void delete(Long plantId, Long tagId);
    Tag getRandomColoredTag(String name);
}
