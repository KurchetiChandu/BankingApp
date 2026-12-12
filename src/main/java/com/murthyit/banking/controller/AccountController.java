package com.murthyit.banking.controller;


import com.murthyit.banking.dto.AccountDto;
import com.murthyit.banking.dto.TransactionDto;
import com.murthyit.banking.dto.TransferFundDto;
import com.murthyit.banking.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Add Account Method
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);

    }

    // Get  Account  By ID Method
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
        return new ResponseEntity<>(accountService.getAccountById(id),HttpStatus.OK);

    }

    //Deposite Amount
    @PutMapping("/{id}/deposite")
  public ResponseEntity<AccountDto>  deposite(@PathVariable Long id, @RequestBody Map<String,Double> request){
           Double amount=request.get("amount");
             return new ResponseEntity<>(accountService.deposite(id,amount),HttpStatus.OK);
    }
    //Withdraw amount
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdraw(@PathVariable Long id,@RequestBody Map<String,Double> request){
        Double amount=request.get("amount");
        return new ResponseEntity<>(accountService.withdraw(id,amount),HttpStatus.OK);
    }

    //Get All Accounts
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        return new ResponseEntity<>(accountService.getAllAccounts(),HttpStatus.OK);
    }

    //Delete Account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
      accountService.deleteAccount(id);
      return new ResponseEntity<>("Account Deleted Successfully",HttpStatus.OK);
    }

    // Build transfer REST API
    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@RequestBody TransferFundDto transferFundDto){
        accountService.transferFunds(transferFundDto);
        return  ResponseEntity.ok("Transfer Successful");

    }

    // Build transactions REST API
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionDto>> fetchAccountTransactions(@PathVariable("id") Long accountId){
        List<TransactionDto> transactions = accountService.getAccountTransactions(accountId);
        return ResponseEntity.ok(transactions);
    }
}


