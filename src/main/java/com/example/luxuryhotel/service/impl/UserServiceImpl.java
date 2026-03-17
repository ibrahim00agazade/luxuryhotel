package com.example.luxuryhotel.service.impl;

import com.example.luxuryhotel.dto.request.UserRegisterRequest;
import com.example.luxuryhotel.entity.User;
import com.example.luxuryhotel.enums.Role;
import com.example.luxuryhotel.exception.UserAlreadyExistsException;
import com.example.luxuryhotel.repository.UserRepository;
import com.example.luxuryhotel.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public void registerUser(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("User with email " + request.email() + " already exists");
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);

        userRepository.save(user);
    }
}