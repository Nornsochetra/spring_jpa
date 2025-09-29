package com.example.praticejpa.DTO.Model;


import com.example.praticejpa.DTO.Response.ModelResponse.PassportResponse;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "passport_tb")
@Data
public class PassportModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer number;

    @OneToOne
    @JoinColumn(name = "person_id")
    @JsonBackReference
    private PersonModel person;

    public PassportResponse toPassportResponse(){
        return new PassportResponse(this.id,this.number);
    }
}
