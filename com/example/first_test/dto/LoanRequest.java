package com.example.first_test.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class LoanRequest {


    @Min(value=1)
	int tenure;

    @Min(value =1 , message="Insert only one value")
	int balanceEMI;
    @NotNull()

     @NotBlank
	String borrower;

    @NotBlank
	String dateBorrowed;

	boolean status;
    @Max(value=20000)
    @Min(value=2000)
	double amount;
	
	
	
	
//	{		"tenure": 3,
//	"balanceEMI": 36,
//	"borrower": "John Doe",
//	"dateBorrowed":"2025-11-27",
//	 "status":true,
//	 "amount":1000000
//
//}
	
	

	public String getBorrower() {
		return borrower;
	}
	public void setBorrower(String borrower) {
		this.borrower = borrower;
	}
	public String getDateBorrowed() {
		return dateBorrowed;
	}
	public void setDateBorrowed(String dateBorrowed) {
		this.dateBorrowed = dateBorrowed;
	}
//	public double getDate() {
//		return date;
//	}
//	public void setDate(double date) {
//		this.date = date;
//	}
	
	
	
	
	public int getTenure() {
		return tenure;
	}
	public void setTenure(int tenure) {
		this.tenure = tenure;
	}
	public int getBalanceEMI() {
		return balanceEMI;
	}
	public void setBalanceEMI(int balanceEMI) {
		this.balanceEMI = balanceEMI;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	
	
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	@Override
	public String toString() {
		return "Loan [ tenure=" + tenure + ", balanceEMI=" + balanceEMI + ", borrower=" + borrower
				+ ", dateBorrowed=" + dateBorrowed + ", status=" + status + ", amount=" + amount + "]";
	}
	
	
	
	

}
