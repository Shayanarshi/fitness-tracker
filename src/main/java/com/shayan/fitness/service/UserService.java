package com.shayan.fitness.service;

import com.shayan.fitness.model.User;
import com.shayan.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    public User register(User user) {
       return userRepository.save(user);
    }
}
