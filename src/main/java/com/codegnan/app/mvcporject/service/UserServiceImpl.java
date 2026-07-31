package com.codegnan.app.mvcporject.service;

import com.codegnan.app.mvcporject.dao.UserDao;
import com.codegnan.app.mvcporject.dao.UserDaoImpl;
import com.codegnan.app.mvcporject.dto.CredentialsDto;
import com.codegnan.app.mvcporject.dto.UserDto;
import com.codegnan.app.mvcporject.entity.User;

import java.util.List;

public class UserServiceImpl implements UserService {
    UserDao userDao = new UserDaoImpl();

    @Override
    public boolean signUp(UserDto userDto, CredentialsDto credentialsDto) {
        return userDao.save(userDto, credentialsDto);
    }

    @Override
    public boolean deleteUser(int userId) {
        return userDao.deleteByUserId(userId);
    }

    @Override
    public boolean resetPassword(int userId, String newLoginPassword) {
        return userDao.updateLoginPasswordByUserId(userId, newLoginPassword);
    }

    @Override
    public List<User> getUsersList() {
        return userDao.getAllUsers();
    }

    @Override
    public User signIn(String username, String loginPassword) {
        return userDao.findByUsernameAndLoginPassword(username, loginPassword);
    }
}