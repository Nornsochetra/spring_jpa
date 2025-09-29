package com.example.praticejpa.DTO.Request;

import lombok.Builder;
import lombok.Data;

@Data
public class UserRequest {
    private String username;
    private String email;
    private String phone;
    private Integer age;
}
