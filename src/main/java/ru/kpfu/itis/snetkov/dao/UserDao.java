package ru.kpfu.itis.snetkov.dao;

import ru.kpfu.itis.snetkov.entity.User;

import java.util.List;

public interface UserDao {
    List<User> getAll();
    boolean save(User user);
    User getUser(String username);
    User getById(Long id);
    void update(User user);
    boolean delete(Long id);
}
