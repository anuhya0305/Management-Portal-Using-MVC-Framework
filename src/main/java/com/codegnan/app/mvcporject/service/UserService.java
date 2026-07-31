package com.codegnan.app.mvcporject.service;

import com.codegnan.app.mvcporject.dto.CredentialsDto;
import com.codegnan.app.mvcporject.dto.UserDto;
import com.codegnan.app.mvcporject.entity.User;

import java.util.List;

public interface UserService {
    boolean signUp(UserDto userDto, CredentialsDto credentialsDto);
    boolean deleteUser(int userId);
    boolean resetPassword(int userId, String newLoginPassword);
    List<User> getUsersList();
    User signIn(String username, String loginPassword);
}