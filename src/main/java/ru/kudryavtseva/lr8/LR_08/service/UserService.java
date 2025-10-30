package ru.kudryavtseva.lr8.LR_08.service;

import ru.kudryavtseva.lr8.LR_08.dto.UserDto;
import ru.kudryavtseva.lr8.LR_08.entity.User;

import java.util.List;


public interface UserService {

    void saveUser(UserDto userDto);

    User findUserByEmail(String email);

    List<UserDto> findAllUsers();
}
