package ru.kpfu.itis.snetkov.dao.impl;

import ru.kpfu.itis.snetkov.dao.TagsDao;
import ru.kpfu.itis.snetkov.entity.Tag;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TagsDaoImpl implements TagsDao {
    private final Connection connection;

    public TagsDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Tag> findAll() {
        String sql = "SELECT * FROM tags";
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);
            List<Tag> tags = new ArrayList<>();
            while (resultSet.next()) {
                tags.add(extractTagFromResultSet(resultSet));
            }
            return tags;
        } catch (SQLException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public Tag findById(Long id) {
        String sql = "SELECT * FROM tags WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return extractTagFromResultSet(resultSet);
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public Tag findByName(String name) {
        String sql = "SELECT * FROM tags WHERE name = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return extractTagFromResultSet(resultSet);
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public List<Tag> findByPlantId(Long plantId) {
        String sql = """
            SELECT t.* FROM tags t 
            JOIN plant_tags pt ON t.id = pt.tag_id 
            WHERE pt.plant_id = ?
            ORDER BY t.name
            """;
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, plantId);
            ResultSet resultSet = statement.executeQuery();
            List<Tag> tags = new ArrayList<>();
            while (resultSet.next()) {
                tags.add(extractTagFromResultSet(resultSet));
            }
            return tags;
        } catch (SQLException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public boolean save(Tag tag) {
        String sql = "INSERT INTO tags (name, color) VALUES (?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, tag.getName());
            preparedStatement.setString(2, tag.getColor());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        tag.setId(findByName(tag.getName()).getId());
                    }
                }
            }
            return affectedRows > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void addTagToPlant(Long plantId, Long tagId) {
        String checkSql = "SELECT COUNT(*) FROM plant_tags WHERE plant_id = ? AND tag_id = ?";
        try (PreparedStatement checkStatement = connection.prepareStatement(checkSql)) {
            checkStatement.setLong(1, plantId);
            checkStatement.setLong(2, tagId);
            ResultSet rs = checkStatement.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return; // Тег уже добавлен
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error checking tag relation", e);
        }

        String sql = "INSERT INTO plant_tags (plant_id, tag_id) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, plantId);
            statement.setLong(2, tagId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error adding tag to plant", e);
        }
    }

    @Override
    public void removeTagFromPlant(Long plantId, Long tagId) {
        String sql = "DELETE FROM plant_tags WHERE plant_id = ? AND tag_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, plantId);
            statement.setLong(2, tagId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error removing tag from plant", e);
        }
    }

    @Override
    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) FROM tags WHERE name = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            return resultSet.next() && resultSet.getInt(1) > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error checking tag existence: " + name, e);
        }
    }

    private Tag extractTagFromResultSet(ResultSet resultSet) throws SQLException {
        return new Tag(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getString("color")
        );
    }
}
