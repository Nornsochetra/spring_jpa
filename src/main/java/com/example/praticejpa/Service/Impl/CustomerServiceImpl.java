package com.example.praticejpa.Service.Impl;

import com.example.praticejpa.DTO.Model.CustomerModel;
import com.example.praticejpa.DTO.Request.CustomerRequest;
import com.example.praticejpa.Repository.CustomerRepository;
import com.example.praticejpa.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public List<CustomerModel> findAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public CustomerModel insertCustomer(CustomerRequest customerRequest) {
        CustomerModel customerModel = new CustomerModel();
        customerModel.setFirstName(customerRequest.getFirstName());
        customerModel.setLastName(customerRequest.getLastName());
        customerModel.setEmail(customerRequest.getEmail());
        return customerRepository.save(customerModel);
    }

    @Override
    public CustomerModel changeCustomer(long id, CustomerRequest customerRequest) {
        CustomerModel customerModel = customerRepository.findById(id).orElse(null);
        customerModel.setFirstName(customerRequest.getFirstName());
        customerModel.setLastName(customerRequest.getLastName());
        customerModel.setEmail(customerRequest.getEmail());
        return customerRepository.save(customerModel);
    }

    @Override
    public Void deleteCustomer(long id) {
        customerRepository.deleteById(id);
        return null;
    }

    @Override
    public CustomerModel retrieveLastUser() {
        return customerRepository.findTopByOrderByIdDesc();
    }
}
