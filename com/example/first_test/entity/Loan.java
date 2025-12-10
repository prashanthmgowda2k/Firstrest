package com.example.first_test.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Loan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	long loanId;
	int tenure;
	int balanceEMI;
	String borrower;
	String dateBorrowed;
	boolean status;
	double amount;
	
	
	
	
//	{		"tenure": 3,
//	"balanceEMI": 36,
//	"borrower": "John Doe",
//	"dateBorrowed":"2025-11-27",
//	 "status":true,
//	 "amount":1000000
//
//}
	
	
	public long getLoanId() {
		return loanId;
	}
	public void setLoanId(long loanId) {
		this.loanId = loanId;
	}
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
		return "Loan [loanId=" + loanId + ", tenure=" + tenure + ", balanceEMI=" + balanceEMI + ", borrower=" + borrower
				+ ", dateBorrowed=" + dateBorrowed + ", status=" + status + ", amount=" + amount + "]";
	}
	
	
	
	

}
