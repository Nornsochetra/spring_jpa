package com.example.praticejpa.Service;

import com.example.praticejpa.DTO.Model.CustomerModel;
import com.example.praticejpa.DTO.Request.CustomerRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CustomerService {
    List<CustomerModel> findAllCustomer();

    CustomerModel insertCustomer(CustomerRequest customerRequest);

    CustomerModel changeCustomer(long id, CustomerRequest customerRequest);

    Void deleteCustomer(long id);

    CustomerModel retrieveLastUser();
}
