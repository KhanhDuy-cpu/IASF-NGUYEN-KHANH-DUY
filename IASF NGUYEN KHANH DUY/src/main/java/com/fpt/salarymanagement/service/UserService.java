package com.fpt.salarymanagement.service;

import com.fpt.salarymanagement.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    List<User> searchUsers(String name);
    User getUserById(Long id);
    void saveUser(User user) throws Exception;
    void updateUser(User user) throws Exception;
    void deleteUser(Long id);
}
