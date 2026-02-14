package ru.kpfu.itis.snetkov.service.impl;

import ru.kpfu.itis.snetkov.dao.TagsDao;
import ru.kpfu.itis.snetkov.entity.Tag;
import ru.kpfu.itis.snetkov.service.TagService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class TagServiceImpl implements TagService {
    private TagsDao tagsDao;

    public TagServiceImpl(TagsDao tagsDao) {
        this.tagsDao = tagsDao;
    }

    @Override
    public List<String> convert(String line) {
        List<String> tags = Arrays.stream(line.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty()).toList();
        if (tags.isEmpty()) {
            return new ArrayList<>();
        } else return tags;
    }

    @Override
    public void addTagsToPlant(Long plantId, List<String> tagNames) {
        for (String name : tagNames) {
            Tag tag = tagsDao.findByName(name);
            if (tag == null) {
                tag = getRandomColoredTag(name);
                tagsDao.save(tag);
            }
            tagsDao.addTagToPlant(plantId, tag.getId());
        }
    }

    @Override
    public void delete(Long plantId, Long tagId) {
        tagsDao.removeTagFromPlant(plantId, tagId);
    }

    @Override
    public Tag getRandomColoredTag(String name) {
        String[] colors = {
                "#EF4444",
                "#F59E0B",
                "#10B981",
                "#3B82F6",
                "#8B5CF6",
                "#EC4899",
                "#06B6D4"
        };
        Random random = new Random();
        String tagColor = colors[random.nextInt(colors.length)];
        return new Tag(name, tagColor);
    }
}
