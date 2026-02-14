package ru.kpfu.itis.snetkov.dao.impl;

import ru.kpfu.itis.snetkov.dao.CommentDao;
import ru.kpfu.itis.snetkov.entity.Comment;
import ru.kpfu.itis.snetkov.entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommentDaoImpl implements CommentDao {
    private final Connection connection;

    public CommentDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean save(Comment comment) {
        String sql = "insert into comments (user_id, plant_id, text) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, comment.getUserId());
            statement.setLong(2, comment.getPlantId());
            statement.setString(3, comment.getText());
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public List<Comment> getByPlantId(Long plantId) {
        String sql = "SELECT c.*, u.username FROM comments c " +
                "JOIN users u ON u.id = c.user_id " +
                "WHERE c.plant_id = ? " +
                "ORDER BY c.created_at DESC";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, plantId);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Comment> comments = new ArrayList<>();

                while (resultSet.next()) {
                    comments.add(
                            new Comment(
                                    resultSet.getLong("id"),
                                    resultSet.getString("username"),
                                    resultSet.getLong("user_id"),
                                    resultSet.getLong("plant_id"),
                                    resultSet.getString("text"),
                                    resultSet.getTimestamp("created_at")
                            )
                    );
                }
                return comments;
            }
        } catch (SQLException e) {
            return new ArrayList<>();
        }
    }
}
