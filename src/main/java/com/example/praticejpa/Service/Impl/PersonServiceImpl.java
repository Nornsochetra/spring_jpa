package com.example.praticejpa.Service.Impl;

import com.example.praticejpa.DTO.Model.PassportModel;
import com.example.praticejpa.DTO.Model.PersonModel;
import com.example.praticejpa.DTO.Request.PersonRequest;
import com.example.praticejpa.Repository.PersonRepository;
import com.example.praticejpa.Service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public List<PersonModel> retrieveAllPerson() {
        return personRepository.findAll();
    }

    @Override
    public PersonModel insertPerson(PersonRequest personRequest) {
        PersonModel personModel = new PersonModel();
        personModel.setFirstName(personRequest.getFirstName());
        personModel.setLastName(personRequest.getLastName());

        if (personRequest.getPassportRequest() != null) {
            PassportModel passportModel = new PassportModel();
            passportModel.setNumber(personRequest.getPassportRequest().getNumber());
            passportModel.setPerson(personModel);
            personModel.setPassport(passportModel);
        }
        return personRepository.save(personModel);
    }

    @Override
    public PersonModel changePersonById(long id, PersonRequest personRequest) {
        PersonModel personModel = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id: " + id));
        personModel.setFirstName(personRequest.getFirstName());
        personModel.setLastName(personRequest.getLastName());

        if (personRequest.getPassportRequest() != null) {
            if (personModel.getPassport() != null) {
                personModel.getPassport().setNumber(personRequest.getPassportRequest().getNumber());
            }else {
                PassportModel passportModel = new PassportModel();
                passportModel.setNumber(personRequest.getPassportRequest().getNumber());
                passportModel.setPerson(personModel);
                personModel.setPassport(passportModel);
            }
        }
        return personRepository.save(personModel);
    }
//    @Override
//    public PersonModel changePersonById(long id, PersonRequest personRequest) {
//        // Find person or throw error

//
//        // Update person fields
//        personModel.setFirstName(personRequest.getFirstName());
//        personModel.setLastName(personRequest.getLastName());
//
//        // Handle passport update
//        if (personRequest.getPassportRequest() != null) {
//            if (personModel.getPassport() != null) {
//                // update existing passport
//                personModel.getPassport()
//                        .setNumber(personRequest.getPassportRequest().getNumber());
//            } else {
//                // create new passport and set relation
//                PassportModel passportModel = new PassportModel();
//                passportModel.setNumber(personRequest.getPassportRequest().getNumber());
//                passportModel.setPerson(personModel); // maintain both sides
//                personModel.setPassport(passportModel);
//            }
//        }
//
//        // Save and return
//        return personRepository.save(personModel);
//    }

}
