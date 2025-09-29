package com.example.praticejpa.Controller;

import com.example.praticejpa.DTO.Model.PersonModel;
import com.example.praticejpa.DTO.Request.PersonRequest;
import com.example.praticejpa.DTO.Response.ApiResponse.ApiResponse;
import com.example.praticejpa.Service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PersonModel>>> getAllPerson(){
        List<PersonModel> personModels = personService.retrieveAllPerson();

        ApiResponse<List<PersonModel>> response = ApiResponse.<List<PersonModel>>builder()
                .createdAt(LocalDateTime.now())
                .message("Retrieves all user successfully")
                .status(HttpStatus.OK)
                .payload(personModels)
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PersonModel>> addPerson(@RequestBody PersonRequest personRequest){
        PersonModel personModel = personService.insertPerson(personRequest);

        ApiResponse<PersonModel> response = ApiResponse.<PersonModel>builder()
                .createdAt(LocalDateTime.now())
                .message("Add person successfully")
                .status(HttpStatus.CREATED)
                .payload(personModel)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PersonModel>> updatePersonById(@PathVariable long id,@RequestBody PersonRequest personRequest){
        PersonModel personModel = personService.changePersonById(id,personRequest);

        ApiResponse<PersonModel> response = ApiResponse.<PersonModel>builder()
                .createdAt(LocalDateTime.now())
                .message("update person successfully")
                .status(HttpStatus.OK)
                .payload(personModel)
                .build();
        return ResponseEntity.ok(response);
    }
}
