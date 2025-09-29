package com.example.praticejpa.Service;

import com.example.praticejpa.DTO.Model.PersonModel;
import com.example.praticejpa.DTO.Request.PersonRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PersonService {
    List<PersonModel> retrieveAllPerson();

    PersonModel insertPerson(PersonRequest personRequest);

    PersonModel changePersonById(long id, PersonRequest personRequest);

}
