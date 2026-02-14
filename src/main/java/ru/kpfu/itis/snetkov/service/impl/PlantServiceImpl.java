package ru.kpfu.itis.snetkov.service.impl;

import ru.kpfu.itis.snetkov.dao.PlantDao;
import ru.kpfu.itis.snetkov.dao.TagsDao;
import ru.kpfu.itis.snetkov.dto.PlantCardDto;
import ru.kpfu.itis.snetkov.dto.PlantInfoDto;
import ru.kpfu.itis.snetkov.dto.PlantTestDto;
import ru.kpfu.itis.snetkov.entity.Plant;
import ru.kpfu.itis.snetkov.entity.PlantTag;
import ru.kpfu.itis.snetkov.service.PlantService;

import java.util.List;

public class PlantServiceImpl implements PlantService {
    private PlantDao plantDao;
    private TagsDao tagsDao;

    public PlantServiceImpl(PlantDao plantDao, TagsDao tagsDao) {
        this.plantDao = plantDao;
        this.tagsDao = tagsDao;
    }

    @Override
    public List<PlantCardDto> getPlantsCards() {
        return plantDao.getAll().stream()
                .map(this::convertToCardDto)
                .toList();
    }

    @Override
    public PlantInfoDto getPlantById(Long id) {
        Plant plant = plantDao.getById(id);
        if (plant == null) {
            return null;
        }
        return convertToInfoDto(plant);
    }

    @Override
    public PlantInfoDto getPlantByName(String name) {
        Plant plant = plantDao.getByName(name);
        if (plant == null) {
            return null;
        }
        return convertToInfoDto(plant);
    }

    @Override
    public boolean createPlant(Plant plant) {
        if (plant.getName() == null || plant.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Plant name cannot be empty");
        }

        if (plantDao.getByName(plant.getName()) != null) {
            throw new IllegalArgumentException("Plant with name '" + plant.getName() + "' already exists");
        }

        return plantDao.save(plant);
    }

    @Override
    public boolean updatePlant(Plant plant) {
        if (plantDao.getById(plant.getId()) == null) {
            throw new IllegalArgumentException("Plant not found with id: " + plant.getId());
        }

        return plantDao.update(plant);
    }

    @Override
    public boolean deletePlant(Long id) {
        return plantDao.delete(id);
    }

    @Override
    public List<PlantTestDto> getPlantsByDanger(int danger) {
        return plantDao.getByDangerLevel(danger).stream()
                .map(this::convertToTestDto)
                .toList();
    }

    @Override
    public List<PlantTestDto> getPlantsFromMinToMaxDanger(int min, int max) {
        return plantDao.getByDangerLevelBetween(min, max).stream()
                .map(this::convertToTestDto)
                .toList();
    }

    private PlantCardDto convertToCardDto(Plant plant) {
        PlantCardDto card = new PlantCardDto(
                plant.getId(),
                plant.getName(),
                plant.getDangerLevel()
        );
        card.setPlantTags(tagsDao.findByPlantId(plant.getId()));
        return card;
    }

    private PlantInfoDto convertToInfoDto(Plant plant) {
        PlantInfoDto info = new PlantInfoDto(
                plant.getId(),
                plant.getName(),
                plant.getCategory(),
                plant.getDangerLevel(),
                plant.getDescription(),
                plant.getSafetyInfo(),
                plant.getImageUrl(),
                plant.getCreatedAt()
        );
        info.setPlantTags(tagsDao.findByPlantId(plant.getId()));
        return info;
    }

    private PlantTestDto convertToTestDto(Plant plant) {
        return new PlantTestDto(
                plant.getId(),
                plant.getName(),
                plant.getImageUrl(),
                plant.getDangerLevel()
        );
    }
}
