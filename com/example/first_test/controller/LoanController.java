package com.example.first_test.controller;


import java.util.List;

import com.example.first_test.dto.LoanRequest;
import jakarta.validation.Valid;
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


import com.example.first_test.entity.Loan;
import com.example.first_test.service.LoanService;

@RestController
@RequestMapping("/loan/api/v1.0")
public class LoanController {
	
	@Autowired
	LoanService service;
	
	
	//http://localhost:3036/loan/api/v1.0/create
//	@PostMapping(value = "/create", consumes= MediaType.APPLICATION_JSON_VALUE, produces=MediaType.APPLICATION_JSON_VALUE)
	@PostMapping("/create")
	public ResponseEntity<Loan> loanApplication(@RequestBody @Valid LoanRequest loan) {
		Loan newLoan=service.addLoan(loan);
		return new ResponseEntity<>(newLoan, HttpStatus.OK);
//		HttpHeaders header = new HttpHeaders();
//		header.add("xx-created-by","anil");
//		header.add("content-type","application/json");
//		return new ResponseEntity<Loan>(newLoan,header,HttpStatus.OK);
//		
		
		
	}
	
	@GetMapping("/fetch/{lid}")
	public ResponseEntity<Loan> getLoan(@PathVariable @Valid Long lid) {
//		if(false){
//
//        }else{
//
//        }
//            throw new NullPointerException("from get Mapping");
        return new ResponseEntity<>(service.getLoan(lid),HttpStatus.OK);

	}
	
	@GetMapping("/all")
	public List<Loan> getLoans() {
        return service.getLoans();
	}
	
	@PutMapping("/update1")
	public Loan doUpdate1(@RequestBody Loan loan) {
		return service.update(loan);
	}
	
	@PutMapping("/update2")
	public Loan doUpdate2(@RequestBody Loan loan) {
		return service.update2(loan);
	}
	
	@DeleteMapping("/delete{loanID}")
	public ResponseEntity<Loan> deleteLoan(@PathVariable long loanID) {
		service.deleteLoan(loanID);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

}
