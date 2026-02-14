package ru.kpfu.itis.snetkov.service;


import ru.kpfu.itis.snetkov.dto.UserDto;
import ru.kpfu.itis.snetkov.entity.User;

import java.util.List;

public interface UserService {
    List<UserDto> getUsers();
    UserDto getUser(String username);
    boolean save(User user);
    boolean changeRole(Long id, String newRole);
    boolean auth(String username, String password);
    void update(User user);
    boolean delete(Long id);
}
