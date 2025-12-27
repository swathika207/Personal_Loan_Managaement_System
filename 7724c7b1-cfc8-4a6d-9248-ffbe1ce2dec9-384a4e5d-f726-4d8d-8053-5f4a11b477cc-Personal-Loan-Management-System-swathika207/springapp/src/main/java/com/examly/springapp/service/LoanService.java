package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;



@Service
public class LoanService {
    @Autowired
private LoanRepo loanRepo;

public Loan addLoan(Loan loan) {
    return loanRepo.save(loan);
}

public Loan updateLoan(Long id, Loan loan) {
    Loan existing = loanRepo.findById(id).orElse(null);
    if (existing != null) {
        existing.setLoanAmount(loan.getLoanAmount());
        existing.setInterestRate(loan.getInterestRate());
        existing.setTenureMonths(loan.getTenureMonths());
        existing.setStatus(loan.getStatus());
        existing.setCustomer(loan.getCustomer());
        existing.setLoanType(loan.getLoanType());
        return loanRepo.save(existing);
    }
    return null;
}

public Loan getLoanById(Long id) {
    return loanRepo.findById(id).orElse(null);
}

public List<Loan> getAllLoans() {
    return loanRepo.findAll();
}

public List<Loan> getLoansByStatus(String status) {
    return loanRepo.findByStatus(status);
}



}