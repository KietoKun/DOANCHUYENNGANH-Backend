package com.doan.userservice.domain.service;

import com.doan.userservice.application.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service
public class UserDomainService {
    public void validateRegistration(UserDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        if (dto.getRole() == null) {
            throw new IllegalArgumentException("Role is required");
        }
        // Thêm validate unique username (gọi repo ở app service nếu cần)
    }
}