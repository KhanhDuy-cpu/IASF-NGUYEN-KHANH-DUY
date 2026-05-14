package com.fpt.salarymanagement.service;

import com.fpt.salarymanagement.entity.User;
import com.fpt.salarymanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public List<User> searchUsers(String name) {
        if (name == null || name.trim().isEmpty()) {
            return userRepository.findAll();
        }
        return userRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public User getUserById(Long id) {
        Optional<User> optional = userRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        }
        throw new RuntimeException(" User not found for id :: " + id);
    }

    @Override
    public void saveUser(User user) throws Exception {
        if (userRepository.existsByName(user.getName())) {
            throw new Exception("Unable to create. A User with name " + user.getName() + " already exist.");
        }
        userRepository.save(user);
    }

    @Override
    public void updateUser(User user) throws Exception {
        if (userRepository.existsByNameAndIdNot(user.getName(), user.getId())) {
            throw new Exception("Unable to update. A User with name " + user.getName() + " already exist.");
        }
        userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        this.userRepository.deleteById(id);
    }
}
