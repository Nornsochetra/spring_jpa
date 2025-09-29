package com.example.praticejpa.DTO.Request;

import lombok.Data;

@Data
public class PersonRequest {
    private String firstName;
    private String lastName;
    private PassportRequest passportRequest;
}
