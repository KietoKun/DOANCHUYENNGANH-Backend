package com.doan.userservice.application.dto;

import com.doan.userservice.domain.model.Address;
import com.doan.userservice.domain.model.Role;
import lombok.Data;

@Data
public class UserDTO {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNo;
    private Integer yearOfBirth;
    private Address address;
    private Role role;
    private Long storeId;
}