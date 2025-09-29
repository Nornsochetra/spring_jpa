package com.example.praticejpa.DTO.Model;

import com.example.praticejpa.DTO.Response.ModelResponse.PersonResponse;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "person_tb")
@Data
public class PersonModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String firstName;
    private String lastName;

    @OneToOne(mappedBy = "person",cascade = CascadeType.ALL)
    private PassportModel passport;

    public PersonResponse toPersonResponse(){
        return new PersonResponse(this.id,this.firstName,this.lastName,this.passport.toPassportResponse());
    }
}
