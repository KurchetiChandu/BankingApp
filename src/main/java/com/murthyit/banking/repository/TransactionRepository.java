package com.murthyit.banking.repository;

import com.murthyit.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository  extends JpaRepository<Transaction,Long> {

    List<Transaction> findByAccountIdOrderByTimestampDesc(Long id);

}
