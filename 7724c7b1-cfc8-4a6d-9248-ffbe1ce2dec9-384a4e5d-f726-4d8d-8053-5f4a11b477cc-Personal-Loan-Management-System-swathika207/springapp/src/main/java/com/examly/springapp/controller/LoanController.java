package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Loan;
import com.examly.springapp.service.LoanService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;
    @GetMapping("/{id}")
    public ResponseEntity<Loan> getLoanById(@PathVariable Long id) {
        return new ResponseEntity<>(loanService.getLoanById(id), HttpStatus.OK);
    }

@PostMapping
public ResponseEntity<Loan> addLoan(@RequestBody Loan loan) {
    return new ResponseEntity<>(loanService.addLoan(loan), HttpStatus.CREATED);
}

@PutMapping("/{id}")
public ResponseEntity<Loan> updateLoan(
        @PathVariable Long id,
        @RequestBody Loan loan) {
    return new ResponseEntity<>(loanService.updateLoan(id, loan), HttpStatus.OK);
}
@GetMapping 
public ResponseEntity<List<Loan>> getAllLoans() { 
    return new ResponseEntity<>(loanService.getAllLoans(), HttpStatus.OK); 
}

@GetMapping("/json/{id}")
public ResponseEntity<Loan> getLoanByIdJson(@PathVariable Long id) {
    return new ResponseEntity<>(loanService.getLoanById(id), HttpStatus.OK);
}

@GetMapping("/status/{status}")
public ResponseEntity<?> getLoansByStatus(@PathVariable String status) {
    List<Loan> loans = loanService.getLoansByStatus(status);
    if (loans.isEmpty()) {
        return new ResponseEntity<>("No loans found with status: " + status, HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(loans, HttpStatus.OK);
}












}