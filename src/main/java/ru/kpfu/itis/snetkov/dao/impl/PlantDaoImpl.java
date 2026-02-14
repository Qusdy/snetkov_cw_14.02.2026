package ru.kpfu.itis.snetkov.dao.impl;

import ru.kpfu.itis.snetkov.dao.PlantDao;
import ru.kpfu.itis.snetkov.entity.Plant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantDaoImpl implements PlantDao {
    private final Connection connection;

    public PlantDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Plant> getAll() {
        String sql = "select * from plants";
        try (Statement statement = connection.createStatement()){

            ResultSet resultSet = statement.executeQuery(sql);
            List<Plant> plants = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    plants.add(
                            mapPlant(resultSet)
                    );
                }
            }
            return plants;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Plant getById(Long id) {
        String sql = "SELECT * FROM plants WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return mapPlant(resultSet);
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public Plant getByName(String name) {
        String sql = "SELECT * FROM plants WHERE name = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return mapPlant(resultSet);
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public List<Plant> getByCategory(String category) {
        String sql = "SELECT * FROM plants WHERE category = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, category);
            ResultSet resultSet = statement.executeQuery();
            List<Plant> plants = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    plants.add(
                            mapPlant(resultSet)
                    );
                }
            }
            return plants;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public List<Plant> getByDangerLevel(Integer dangerLevel) {
        String sql = "SELECT * FROM plants WHERE danger_level = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, dangerLevel);
            ResultSet resultSet = statement.executeQuery();
            List<Plant> plants = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    plants.add(
                            mapPlant(resultSet)
                    );
                }
            }
            return plants;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public List<Plant> getByDangerLevelBetween(int min, int max) {
        String sql = "SELECT * FROM plants WHERE danger_level BETWEEN ? AND ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, min);
            statement.setInt(2, max);
            ResultSet resultSet = statement.executeQuery();
            List<Plant> plants = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    plants.add(
                            mapPlant(resultSet)
                    );
                }
            }
            return plants;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public boolean save(Plant plant) {
        String sql = "insert into plants (name, category, danger_level, description, safety_info, image_url) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            toCrud(plant, preparedStatement);
            return preparedStatement.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Plant plant) {
        if (getById(plant.getId()) == null) {
            throw new RuntimeException("Plant not found with id: " + plant.getId());
        }

        String sql = "update plants SET name = ?, category = ?, danger_level = ?, description = ?, safety_info = ?, image_url = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            toCrud(plant, statement);
            statement.setLong(7, plant.getId());
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void toCrud(Plant plant, PreparedStatement statement) throws SQLException {
        statement.setString(1, plant.getName());
        statement.setString(2, plant.getCategory());
        statement.setInt(3, plant.getDangerLevel());
        statement.setString(4, plant.getDescription());
        statement.setString(5, plant.getSafetyInfo());
        statement.setString(6, plant.getImageUrl());
    }

    @Override
    public boolean delete(Long id) {
        if (getById(id) == null) {
            throw new RuntimeException("Plant not found with id: " + id);
        }
        String sql = "delete from plants WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            statement.execute();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    private Plant mapPlant(ResultSet resultSet) throws SQLException {
        return new Plant(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("category"),
                resultSet.getInt("danger_level"),
                resultSet.getString("description"),
                resultSet.getString("safety_info"),
                resultSet.getString("image_url"),
                resultSet.getTimestamp("created_at")
        );
    }
}
