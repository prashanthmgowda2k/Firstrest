package com.example.first_test.service;



import java.util.List;
import java.util.Optional;

import com.example.first_test.dto.LoanRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.first_test.entity.Loan;
import com.example.first_test.repository.LoanRepository;

@Service
public class LoanService {
	
	@Autowired
	LoanRepository repository;
	
	public Loan addLoan(LoanRequest loanreq) {

        Loan loanEntity = new Loan();
        loanEntity.setAmount(loanreq.getAmount());
        loanEntity.setBalanceEMI(loanreq.getBalanceEMI());
        loanEntity.setBorrower(loanreq.getBorrower());

        return repository.save(loanEntity);
	}
	
	public Loan getLoan(long loanid) {
		
		Optional<Loan> optionalLoan=repository.findById(loanid);
		return optionalLoan.get();
	}
	
	public List<Loan> getLoans(){
		return repository.findAll();
	}

	public Loan update(Loan loan) {
		return repository.save(loan);
	}

	public Loan update2(Loan loan) {
		Optional<Loan> optional = repository.findById(loan.getLoanId());
		Loan tempLoan = optional.get();
		
		if(loan.getBorrower()!=null) {
			tempLoan.setBorrower(loan.getBorrower());
		}
		if(loan.getTenure()!=tempLoan.getTenure()) {
			tempLoan.setTenure(loan.getTenure());
		}
		if(loan.getAmount()!=loan.getAmount()) {
			tempLoan.setAmount(loan.getAmount());
		}
		
		return repository.save(tempLoan);
	}

//	public Loan deleteLoan(long loanID) {
//		Optional<Loan> loan=repository.findById(loanID);
//		Loan l = loan.get();
//		
//		if(loan.isPresent()) {
//			return repository.delete(l);
//		}else throw new IllegalArgumentException();
//		
//	}
	

public Loan deleteLoan(long loanID) {
    Optional<Loan> loan = repository.findById(loanID);

    if (loan.isPresent()) {
        Loan existingLoan = loan.get();
        repository.delete(existingLoan);
        return existingLoan; // Return the deleted loan
    } else {
        throw new IllegalArgumentException("Loan with ID " + loanID + " not found");
    }
}

	
	
}
