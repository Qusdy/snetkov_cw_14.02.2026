package ru.kpfu.itis.snetkov.dao;

import ru.kpfu.itis.snetkov.entity.Plant;

import java.util.List;

public interface PlantDao {
    List<Plant> getAll();
    Plant getById(Long id);
    Plant getByName(String name);
    List<Plant> getByCategory(String category);
    List<Plant> getByDangerLevel(Integer dangerLevel);
    List<Plant> getByDangerLevelBetween(int min, int max);
    boolean save(Plant plant);
    boolean update(Plant plant);
    boolean delete(Long id);
}
