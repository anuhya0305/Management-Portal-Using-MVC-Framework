package com.codegnan.app.mvcporject.dao;

import com.codegnan.app.mvcporject.dto.CredentialsDto;
import com.codegnan.app.mvcporject.dto.UserDto;
import com.codegnan.app.mvcporject.entity.User;

import java.util.List;

public interface UserDao {
    boolean save(UserDto userDto, CredentialsDto credentialsDto);
    boolean deleteByUserId(int userId);
    boolean updateLoginPasswordByUserId(int userId, String newLoginPassword);
    List<User> getAllUsers();
    User findByUsernameAndLoginPassword(String username, String loginPassword);
}