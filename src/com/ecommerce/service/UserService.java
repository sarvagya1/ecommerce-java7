package com.ecommerce.service;

import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.util.IdGenerator;

public class UserService {
    private UserRepository userRepository = new UserRepository();

    public User registerUser(String name, String email) {
        int id = IdGenerator.generateId();
        User user = new User(id, name, email);
        userRepository.save(user);
        return user;
    }
}
