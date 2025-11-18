package com.doan.userservice.domain.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Address {
    private String city;
    private String district;
    private String ward;
    // Thêm street nếu cần
}