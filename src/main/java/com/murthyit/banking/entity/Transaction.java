package com.murthyit.banking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long  id;
  private Long  accountId;
  private Double  amount;
  private String transactionType;// DEPOSIT, WITHDRAW, TRANSFER
  private LocalDateTime timestamp;
}
