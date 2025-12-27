package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<Customer> saveCustomer(@RequestBody(required = false) Customer customer) {
        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Customer savedCustomer = customerService.saveCustomer(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Customer customer = customerService.getCustomerById(id);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        Customer updatedCustomer = customerService.updateCustomer(id, customer);
        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }

    @DeleteMapping("/DataCustomer/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        return "Customer deleted successfully";
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
public Page<Customer> getCustomersWithPagination(
        @PathVariable int pageNumber,
        @PathVariable int pageSize) {

    Pageable pageable = PageRequest.of(
            pageNumber,
            pageSize,
            Sort.by("customerId").ascending()
    );

    return customerService.getCustomersWithPagination(pageable);
}

@GetMapping("/email/{email}")
public ResponseEntity<?> getCustomerByEmail(@PathVariable String email) {
    Customer customer = customerService.getCustomerByEmail(email);
    if (customer == null) {
        return new ResponseEntity<>("Customer not found with email: " + email, HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(customer, HttpStatus.OK);
}

@GetMapping("/creditScore/{creditScore}")
public ResponseEntity<?> getCustomersByCreditScore(@PathVariable Double creditScore) {
    List<Customer> customers = customerService.getCustomersByCreditScore(creditScore);
    if (customers.isEmpty()) {
        return new ResponseEntity<>("No customers found with credit score >= " + creditScore, HttpStatus.NOT_FOUND);
    }
    return new ResponseEntity<>(customers, HttpStatus.OK);
}


    
}