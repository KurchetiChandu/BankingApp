package com.murthyit.banking.service;


import com.murthyit.banking.dto.AccountDto;
import com.murthyit.banking.dto.TransactionDto;
import com.murthyit.banking.dto.TransferFundDto;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
   AccountDto getAccountById(Long id);
   AccountDto deposite(Long id,Double amount);
  AccountDto withdraw(Long id,Double amount);
  List<AccountDto> getAllAccounts();
  void deleteAccount(Long id);
  void transferFunds(TransferFundDto transferFundDto);
    List<TransactionDto> getAccountTransactions(Long accountId);
}
