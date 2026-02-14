package ru.kpfu.itis.snetkov.service;

import ru.kpfu.itis.snetkov.dto.PlantCardDto;
import ru.kpfu.itis.snetkov.dto.PlantInfoDto;
import ru.kpfu.itis.snetkov.dto.PlantTestDto;
import ru.kpfu.itis.snetkov.entity.Plant;

import java.util.List;

public interface PlantService {
    List<PlantCardDto> getPlantsCards();
    PlantInfoDto getPlantById(Long id);
    PlantInfoDto getPlantByName(String name);
    boolean createPlant(Plant plant);
    boolean updatePlant(Plant plant);
    boolean deletePlant(Long id);
    List<PlantTestDto> getPlantsByDanger(int danger);
    List<PlantTestDto> getPlantsFromMinToMaxDanger(int min, int max);
}
