package com.murthyit.banking.service.serviceImpl;

import com.murthyit.banking.dto.AccountDto;
import com.murthyit.banking.dto.TransactionDto;
import com.murthyit.banking.dto.TransferFundDto;
import com.murthyit.banking.entity.Account;
import com.murthyit.banking.entity.Transaction;
import com.murthyit.banking.exception.AccountException;
import com.murthyit.banking.mapper.AccountMapper;
import com.murthyit.banking.repository.AccountRepository;
import com.murthyit.banking.repository.TransactionRepository;
import com.murthyit.banking.service.AccountService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private static  final String TRANSACTION_TYPE_DEPOSIT="DEOPSIT";
    private static final String TRANSACTION_TYPE_WITHDRAW="WITHDRAW";
    private static final String TRANSACTION_TYPE_TRANSFER="TRANSFER";

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountServiceImpl(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository=transactionRepository;
    }


    @Override
    public AccountDto createAccount(AccountDto accountDto) {
     Account account=AccountMapper.mapToAccount((accountDto));
     Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
       Account account=accountRepository.findById(id).orElseThrow(()->new AccountException("Account not found with id: "+id));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposite(Long id, Double amount) {
       Account account=accountRepository.findById(id).orElseThrow(()->new AccountException("Account not found with id: "+id));
       Double total=account.getBalance()+amount;
       account.setBalance(total);
        Transaction transaction=new Transaction();
        transaction.setAccountId(id);
        transaction.setAmount(amount);
        transaction.setTransactionType(TRANSACTION_TYPE_DEPOSIT);
        transaction.setTimestamp(LocalDateTime.now());
      Account savedAccount=accountRepository.save(account);
      transactionRepository.save(transaction);
       return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, Double amount) {
      Account  account=accountRepository.findById(id).orElseThrow(()->new AccountException("Account not found with id: "+id));
      if(account.getBalance()<amount){
          throw new RuntimeException("Insufficent Balance");
      }
      Double total=account.getBalance()-amount;
      account.setBalance(total);
      Transaction transaction=new Transaction();
      transaction.setAccountId(id);
      transaction.setAmount(amount);
      transaction.setTransactionType(TRANSACTION_TYPE_WITHDRAW);
      transaction.setTimestamp(LocalDateTime.now());
      Account savedAccount=accountRepository.save(account);
      transactionRepository.save(transaction);
      return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
       List<Account> accounts=accountRepository.findAll();
        return accounts.stream().map((account)->AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {
       Account account=accountRepository.findById(id).orElseThrow(()->new AccountException("Account not found with id: "+id));
    accountRepository.deleteById(id);
    }

    @Override
    public void transferFunds(TransferFundDto transferFundDto) {
        // Retrieve the account from which we send the amount
        Account fromAccount =accountRepository.findById(transferFundDto.getFromAccountId()).orElseThrow(()->new AccountException("Account does not exists"));
        // Retrieve the account to which we send the amount
        Account toAccount =accountRepository.findById(transferFundDto.getToAccountId()).orElseThrow(()->new AccountException("Account does not exists"));

        // Check if the fromAccount has sufficient balance
        if(fromAccount.getBalance() < transferFundDto.getAmount()){
            throw new RuntimeException("Insufficient balance in the from account");

        }
        // Debit the amount from fromAccount object
            fromAccount.setBalance(fromAccount.getBalance() - transferFundDto.getAmount());

        // Credit the amount to toAccount object
        toAccount.setBalance(toAccount.getBalance() + transferFundDto.getAmount());

        // Save the updated accounts
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setAccountId(transferFundDto.getFromAccountId());
        transaction.setAmount(transferFundDto.getAmount());
        transaction.setTransactionType(TRANSACTION_TYPE_TRANSFER);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);
        transactionRepository.save(transaction);

    }

    public List<TransactionDto> getAccountTransactions(Long accountId){
       List<Transaction> transactions=transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
       return transactions.stream().map((transaction)->convertEntityToDto(transaction)).collect(Collectors.toList());
    }

    private TransactionDto convertEntityToDto(Transaction transaction){
        return new TransactionDto(
                transaction.getId(),
                transaction.getAccountId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getTimestamp()
        );
    }
}
