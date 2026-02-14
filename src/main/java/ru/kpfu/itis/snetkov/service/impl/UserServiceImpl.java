package ru.kpfu.itis.snetkov.service.impl;

import ru.kpfu.itis.snetkov.dao.UserDao;
import ru.kpfu.itis.snetkov.dto.UserDto;
import ru.kpfu.itis.snetkov.entity.User;
import ru.kpfu.itis.snetkov.service.UserService;
import ru.kpfu.itis.snetkov.util.PasswordUtil;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    private UserDto convertToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getCreatedAt()
        );
    }

    private boolean isValidRole(String role) {
        return role.equals("USER") || role.equals("MODERATOR") || role.equals("ADMIN");
    }

    @Override
    public List<UserDto> getUsers() {
        List<User> users = userDao.getAll();
        return users.stream()
                .map(this::convertToDto)
                .toList();
    }

    @Override
    public UserDto getUser(String username) {
        User user = userDao.getUser(username);
        if (user == null) {
            return null;
        }
        return convertToDto(user);
    }

    @Override
    public boolean save(User user) {
        if (userDao.getUser(user.getUsername()) != null) {
            return false;
        }
        user.setPasswordHash(PasswordUtil.encrypt(user.getPasswordHash()));
        return userDao.save(user);
    }

    @Override
    public boolean changeRole(Long id, String newRole) {
        User user = userDao.getById(id);
        if (user == null) {
            return false;
        }

        if (!isValidRole(newRole)) {
            return false;
        }

        user.setRole(newRole);
        userDao.update(user);
        return true;
    }

    @Override
    public boolean auth(String username, String password) {
        User user = userDao.getUser(username);
        if (user == null) {
            return false;
        }

        String hashedPassword = PasswordUtil.encrypt(password);
        return user.getPasswordHash().equals(hashedPassword);
    }

    @Override
    public void update(User user) {
        userDao.update(user);
    }

    @Override
    public boolean delete(Long id) {
        return userDao.delete(id);
    }
}
