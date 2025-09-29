package com.example.praticejpa.Controller;

import com.example.praticejpa.DTO.Model.CustomerModel;
import com.example.praticejpa.DTO.Request.CustomerRequest;
import com.example.praticejpa.DTO.Response.ApiResponse.ApiResponse;
import com.example.praticejpa.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/all")
    public ApiResponse<List<CustomerModel>> getAllUCustomer(){
        return ApiResponse.<List<CustomerModel>>builder()
                .createdAt(LocalDateTime.now())
                .message("retrieves all user successfully")
                .status(HttpStatus.OK)
                .payload(customerService.findAllCustomer())
                .build();
    }

    @PostMapping
    public ApiResponse<CustomerModel> createCustomer(@RequestBody CustomerRequest customerRequest){
        return ApiResponse.<CustomerModel>builder()
                .createdAt(LocalDateTime.now())
                .message("create customer successfully")
                .status(HttpStatus.CREATED)
                .payload(customerService.insertCustomer(customerRequest))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<CustomerModel> updateCustomer(@PathVariable long id,@RequestBody CustomerRequest customerRequest){
        return ApiResponse.<CustomerModel>builder()
                .createdAt(LocalDateTime.now())
                .message("update customer successfully")
                .status(HttpStatus.OK)
                .payload(customerService.changeCustomer(id,customerRequest))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCustomer(@PathVariable long id){
        customerService.deleteCustomer(id);
        return ApiResponse.<Void>builder()
                .createdAt(LocalDateTime.now())
                .message("delete customer successfully")
                .status(HttpStatus.OK)
                .build();
    }

    @GetMapping("/last")
    public ApiResponse<CustomerModel> getLastCustomer(){
        return ApiResponse.<CustomerModel>builder()
                .createdAt(LocalDateTime.now())
                .message("retrieves last user successfully")
                .status(HttpStatus.OK)
                .payload(customerService.retrieveLastUser())
                .build();
    }
}
