package com.shayan.fitness.controller;

import com.shayan.fitness.dto.LoginRequest;
import com.shayan.fitness.dto.LoginResponse;
import com.shayan.fitness.dto.RegisterRequest;
import com.shayan.fitness.dto.UserResponse;
import com.shayan.fitness.model.User;
import com.shayan.fitness.repository.UserRepository;
import com.shayan.fitness.security.JwtUtils;
import com.shayan.fitness.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.AuthenticationException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;


    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok(userService.register(registerRequest));
    }



    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest loginRequest) {

        try {
            User user = userRepository.findByEmail(
                    loginRequest.getEmail()
            );

            if (user == null) {
                return ResponseEntity.status(401).build();
            }

            if (!passwordEncoder.matches(
                    loginRequest.getPassword(),
                    user.getPassword())) {

                return ResponseEntity.status(401).build();
            }

            String token = jwtUtils.generateToken(user.getId(), user.getRole().name());

            return ResponseEntity.ok(new LoginResponse(
                    token,
                    userService.mapToResponse(user)
            ));
        } catch (AuthenticationException e) {
            e.printStackTrace();
            return ResponseEntity.status(401).build();
        }
    }
}