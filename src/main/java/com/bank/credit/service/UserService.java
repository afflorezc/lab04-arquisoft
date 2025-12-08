package com.bank.credit.service;

import com.bank.credit.entity.User;
import com.bank.credit.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUser(Long userId){
        return userRepository.findById(userId)
                                 .orElseThrow(() -> new RuntimeException("user not found"));
    }

    public User addUser(Long customerId, String email, String password, User.Role role){

        User user = new User();
        user.setCustomerId(customerId);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);

        return userRepository.save(user);

    }
}
