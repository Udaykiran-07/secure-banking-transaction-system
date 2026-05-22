package com.uday.securebankingsystem.service.impl;

import com.uday.securebankingsystem.dto.request.AccountRequest;
import com.uday.securebankingsystem.dto.request.TransferRequest;
import com.uday.securebankingsystem.dto.response.AccountResponse;
import com.uday.securebankingsystem.dto.response.TransactionResponse;
import com.uday.securebankingsystem.entity.Account;
import com.uday.securebankingsystem.entity.AuditLog;
import com.uday.securebankingsystem.entity.Transaction;
import com.uday.securebankingsystem.repository.AccountRepository;
import com.uday.securebankingsystem.repository.AuditLogRepository;
import com.uday.securebankingsystem.repository.TransactionRepository;
import com.uday.securebankingsystem.service.AccountService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AuditLogRepository auditLogRepository;


    @Override
    public AccountResponse createAccount(
            AccountRequest request) {

        Account account = new Account();

        account.setAccountNumber(
                request.getAccountNumber()
        );

        account.setBalance(
                request.getBalance()
        );

        Account savedAccount =
                accountRepository.save(account);

        return mapToResponse(
                savedAccount
        );
    }


    @Override
    public List<AccountResponse> getAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    @Override
    @Transactional
    public AccountResponse deposit(
            String accountNumber,
            Double amount) {

        Account account =
                accountRepository
                        .findByAccountNumber(accountNumber)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Account not found"
                                ));

        account.setBalance(
                account.getBalance()
                        .add(
                                BigDecimal.valueOf(amount)
                        )
        );

        Account savedAccount =
                accountRepository.save(
                        account
                );

        saveAuditLog(
                "DEPOSIT",
                account.getAccountNumber(),
                amount
        );

        return mapToResponse(
                savedAccount
        );
    }


    @Override
    @Transactional
    public AccountResponse withdraw(
            String accountNumber,
            Double amount) {

        Account account =
                accountRepository
                        .findByAccountNumber(accountNumber)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Account not found"
                                ));

        BigDecimal withdrawAmount =
                BigDecimal.valueOf(
                        amount
                );

        if(account.getBalance()
                .compareTo(withdrawAmount) < 0){

            throw new RuntimeException(
                    "Insufficient Balance"
            );
        }

        account.setBalance(
                account.getBalance()
                        .subtract(
                                withdrawAmount
                        )
        );

        Account savedAccount =
                accountRepository.save(
                        account
                );

        saveAuditLog(
                "WITHDRAW",
                account.getAccountNumber(),
                amount
        );

        return mapToResponse(
                savedAccount
        );
    }


    @Override
    @Transactional
    public TransactionResponse transfer(
            TransferRequest request) {

        Account fromAccount =
                accountRepository
                        .findByAccountNumber(
                                request.getFromAccount()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Sender not found"
                                ));

        Account toAccount =
                accountRepository
                        .findByAccountNumber(
                                request.getToAccount()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Receiver not found"
                                ));

        BigDecimal transferAmount =
                request.getAmount();

        if(fromAccount.getBalance()
                .compareTo(transferAmount) < 0){

            throw new RuntimeException(
                    "Insufficient Balance"
            );
        }

        fromAccount.setBalance(
                fromAccount.getBalance()
                        .subtract(
                                transferAmount
                        )
        );

        toAccount.setBalance(
                toAccount.getBalance()
                        .add(
                                transferAmount
                        )
        );

        accountRepository.save(
                fromAccount
        );

        accountRepository.save(
                toAccount
        );


        Transaction transaction =
                new Transaction();

        transaction.setFromAccount(
                fromAccount.getAccountNumber()
        );

        transaction.setToAccount(
                toAccount.getAccountNumber()
        );

        transaction.setAmount(
                transferAmount
        );

        transaction.setTimestamp(
                LocalDateTime.now()
        );

        transactionRepository.save(
                transaction
        );

        saveAuditLog(
                "TRANSFER",
                fromAccount.getAccountNumber()
                        + " -> "
                        + toAccount.getAccountNumber(),
                transferAmount.doubleValue()
        );

        return TransactionResponse
                .builder()
                .fromAccount(
                        transaction.getFromAccount()
                )
                .toAccount(
                        transaction.getToAccount()
                )
                .amount(
                        transaction.getAmount()
                )
                .timestamp(
                        transaction.getTimestamp()
                )
                .build();
    }


    @Override
    public List<TransactionResponse>
    getTransactions() {

        return transactionRepository
                .findAll()
                .stream()
                .map(transaction ->
                        TransactionResponse
                                .builder()
                                .fromAccount(
                                        transaction.getFromAccount()
                                )
                                .toAccount(
                                        transaction.getToAccount()
                                )
                                .amount(
                                        transaction.getAmount()
                                )
                                .timestamp(
                                        transaction.getTimestamp()
                                )
                                .build()
                )
                .toList();
    }


    private void saveAuditLog(
            String action,
            String account,
            Double amount){

        auditLogRepository.save(
                AuditLog.builder()
                        .action(action)
                        .accountNumber(account)
                        .amount(amount)
                        .timestamp(
                                LocalDateTime.now()
                        )
                        .build()
        );
    }


    private AccountResponse mapToResponse(
            Account account) {

        return AccountResponse
                .builder()
                .id(
                        account.getId()
                )
                .accountNumber(
                        account.getAccountNumber()
                )
                .balance(
                        account.getBalance()
                )
                .build();
    }
}