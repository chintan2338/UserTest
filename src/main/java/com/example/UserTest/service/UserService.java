package com.example.UserTest.service;

import com.example.UserTest.Repository.UserRepository;
import com.example.UserTest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get the all user
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    //Create New User
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    //Update users
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User nahi mila is ID ke liye: " + id));

        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setAge(userDetails.getAge());

        return userRepository.save(user); // Updated user ko save karo
    }

    //Delete the users
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User nahi mila is ID ke liye, delete nahi kiya ja sakta.");
        }
        userRepository.deleteById(id);
    }
}
