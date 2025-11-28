package com.constreturn.manager.application;

import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.constreturn.manager.domain.auth.dto.RegisterRequestDto;
import com.constreturn.manager.infrastructure.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.constreturn.manager.domain.auth.dto.LoginRequestDto;
import com.constreturn.manager.domain.auth.dto.LoginResponseDto;
import com.constreturn.manager.domain.auth.User;
import com.constreturn.manager.domain.auth.IUserRepository;

@Service
public class AuthService {
    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthService(IUserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponseDto login(LoginRequestDto request) {

        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());
        
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid username or password");
        }

        User user = userOpt.get();
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getId());
        
        return new LoginResponseDto(token, user.getUsername(), user.getId());
    }

    public LoginResponseDto register(RegisterRequestDto request) {

        Optional<User> userOpt = userRepository.findByUsername(request.getUsername());

        if (userOpt.isPresent()) {
            throw new RuntimeException("user already exists");
        }

        request.setEncryptedPassword(passwordEncoder.encode(request.getPassword()));

        User entity = userRepository.save(new User(request));
        String token = jwtUtil.generateToken(entity.getUsername(), entity.getId());
        Logger.getLogger(AuthService.class.getName()).log(Level.WARNING, "Registered new user: " + entity.getUsername());
        return new LoginResponseDto(token, entity.getUsername(), entity.getId());
    }
}

