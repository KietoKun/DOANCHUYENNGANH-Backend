package com.doan.userservice.domain.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password; // Hashed
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNo;
    private Integer yearOfBirth;
    @Embedded
    private Address address;
    @Enumerated(EnumType.STRING)
    private Role role;
    private Long storeId; // Cho STAFF/MANAGER/CHEF, liên kết chi nhánh (từ Restaurant Service)
}