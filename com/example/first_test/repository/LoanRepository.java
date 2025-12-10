package com.example.first_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.first_test.entity.Loan;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long>{

    List<Loan> findByBorrowerLike(String patternString);
    List<Loan> findByBorrowerOrderByBorrower(String name);
    List<Loan> findByStatus(boolean loanStatus);
    List<Loan> findByTenureLessThan(Long loanId);
    List<Loan> findByTenureBetween(int tenure1, int tenure2 );
    List<Loan> findByDateBorrowedBefore(String dateBorrowed);
    List<Loan> findByBalanceEMIGreaterThanEqual(int balanceEMI);
    List<Loan> findBorrowerByLoanId(long loanId);

    // for custom queiries, Jpa will not write its own query
    @Query ("Select l.borrower from Loan l where l.loanId= :loanId")
    String findBorrowerById(@Param("loanId") Long loanId);

}
