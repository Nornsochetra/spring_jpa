package com.example.praticejpa.DTO.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "customer_tb")
@Data
public class CustomerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
