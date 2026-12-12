package com.murthyit.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransactionDto {
    private Long id;
    private Long accountId;
    private Double amount;
    private String transactionType;
    private LocalDateTime timestamp;
}
