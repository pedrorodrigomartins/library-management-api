package com.pedrorodrigo.library.repository;

import com.pedrorodrigo.library.entity.Loan;
import com.pedrorodrigo.library.entity.enums.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByUserId(UUID userId);

    List<Loan> findByBookId(UUID bookId);

    List<Loan> findByLoanStatus(LoanStatus loanStatus);
}
