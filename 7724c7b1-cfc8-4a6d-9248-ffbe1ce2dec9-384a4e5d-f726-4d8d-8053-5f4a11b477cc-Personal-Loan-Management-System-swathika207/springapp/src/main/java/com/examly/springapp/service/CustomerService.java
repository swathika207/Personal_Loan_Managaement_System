package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customer saveCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existingCustomer = customerRepo.findById(id).orElse(null);
        if (existingCustomer != null) {
            existingCustomer.setCustomerName(customer.getCustomerName());
            existingCustomer.setEmail(customer.getEmail());
            existingCustomer.setAddress(customer.getAddress());
            existingCustomer.setPhoneNumber(customer.getPhoneNumber());
            existingCustomer.setCreditScore(customer.getCreditScore());
            return customerRepo.save(existingCustomer);
        }
        return null;
    }

    public Page<Customer> getCustomersWithPagination(Pageable pageable) {
    return customerRepo.findAll(pageable);
}

public Customer getCustomerByEmail(String email) {
    return customerRepo.findByEmail(email);
}

public List<Customer> getCustomersByCreditScore(Double creditScore) {
    return customerRepo.findByCreditScoreGreaterThanEqual(creditScore);
}







}