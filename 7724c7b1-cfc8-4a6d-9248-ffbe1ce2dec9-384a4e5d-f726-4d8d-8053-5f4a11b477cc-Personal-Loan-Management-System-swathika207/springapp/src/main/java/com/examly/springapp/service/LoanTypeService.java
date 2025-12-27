package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;



@Service
public class LoanTypeService {

    @Autowired
private LoanTypeRepo loanTypeRepo;

public LoanType addLoanType(LoanType loanType) {
    return loanTypeRepo.save(loanType);
}

public LoanType updateLoanType(Long id, LoanType loanType) {
    LoanType existing = loanTypeRepo.findById(id).orElse(null);
    if (existing != null) {
        existing.setTypeName(loanType.getTypeName());
        existing.setDescription(loanType.getDescription());
        existing.setInterestRate(loanType.getInterestRate());
        return loanTypeRepo.save(existing);
    }
    return null;
}

public LoanType getLoanTypeById(Long id) {
    return loanTypeRepo.findById(id).orElse(null);
}

public List<LoanType> getAllLoanTypes() {
    return loanTypeRepo.findAll();
}



}