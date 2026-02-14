package ru.kpfu.itis.snetkov.dao.impl;

import ru.kpfu.itis.snetkov.dao.UserDao;
import ru.kpfu.itis.snetkov.entity.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {
    private final Connection connection;

    public UserDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<User> getAll() {
        String sql = "select * from users";
        try (Statement statement = connection.createStatement()){

            ResultSet resultSet = statement.executeQuery(sql);
            List<User> users = new ArrayList<>();
            if (resultSet != null) {
                while (resultSet.next()) {
                    users.add(
                        new User(
                            resultSet.getLong("id"),
                            resultSet.getString("username"),
                            resultSet.getString("password_hash"),
                            resultSet.getString("role"),
                            resultSet.getTimestamp("created_at")
                        )
                    );
                }
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean save(User user) {
        String sql = "insert into users (username, password_hash, role) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, user.getPasswordHash());
            preparedStatement.setString(3, user.getRole());

            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getUser(String username) {
        String sql = "select * from users WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new User(
                        resultSet.getLong("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password_hash"),
                        resultSet.getString("role"),
                        resultSet.getTimestamp("created_at")
                );
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public User getById(Long id) {
        String sql = "select * from users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new User(
                        resultSet.getLong("id"),
                        resultSet.getString("username"),
                        resultSet.getString("password_hash"),
                        resultSet.getString("role"),
                        resultSet.getTimestamp("created_at")
                );
            }
            return null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public void update(User user) {
        if (getById(user.getId()) == null) {
            throw new RuntimeException("User not found with id: " + user.getId());
        }

        String sql = "update users SET username = ?, password_hash = ?, role = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getPasswordHash());
            statement.setString(3, user.getRole());
            statement.setLong(4, user.getId());

            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(Long id) {
        if (getById(id) == null) {
            throw new RuntimeException("User not found with id: " + id);
        }
        String sql = "delete from users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);

            statement.execute();
            return true;
        } catch (SQLException e) {
            return false;
        }
    }
}
