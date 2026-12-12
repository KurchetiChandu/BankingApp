package com.murthyit.banking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Getter
@Setter
public class TransferFundDto {

    private Long fromAccountId;
    private Long toAccountId;
    private double amount;
}
