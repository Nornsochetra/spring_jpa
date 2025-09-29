package com.example.praticejpa.Repository;

import com.example.praticejpa.DTO.Model.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Locale;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerModel, Long> {

    CustomerModel findTopByOrderByIdDesc();
}
