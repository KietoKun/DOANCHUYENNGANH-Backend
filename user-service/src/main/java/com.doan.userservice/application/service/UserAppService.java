package com.doan.userservice.application.service;

import com.doan.userservice.application.dto.LoginDTO;
import com.doan.userservice.application.dto.UserDTO;
import com.doan.userservice.domain.model.User;
import com.doan.userservice.domain.repository.UserRepository;
import com.doan.userservice.domain.service.UserDomainService;
import com.doan.userservice.infrastructure.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserAppService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserDomainService userDomainService;
    private final JwtUtil jwtUtil;

    public UserAppService(UserRepository userRepository, PasswordEncoder passwordEncoder,
                          UserDomainService userDomainService, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userDomainService = userDomainService;
        this.jwtUtil = jwtUtil;
    }

    public User register(UserDTO dto) {
        userDomainService.validateRegistration(dto);
        // Check unique username
        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhoneNo(dto.getPhoneNo());
        user.setYearOfBirth(dto.getYearOfBirth());
        user.setAddress(dto.getAddress());
        user.setRole(dto.getRole());
        user.setStoreId(dto.getStoreId());
        return userRepository.save(user);
    }

    public String login(LoginDTO dto) {
        Optional<User> userOpt = userRepository.findByUsername(dto.getUsername());
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
                return jwtUtil.generateToken(user.getUsername(), user.getRole().name());
            }
        }
        throw new RuntimeException("Invalid username or password");
    }

    // Thêm method getUserByToken nếu cần cho validate từ service khác
}