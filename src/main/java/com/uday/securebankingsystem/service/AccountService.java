package com.uday.securebankingsystem.service;

import com.uday.securebankingsystem.dto.request.AccountRequest;
import com.uday.securebankingsystem.dto.request.TransferRequest;
import com.uday.securebankingsystem.dto.response.AccountResponse;
import com.uday.securebankingsystem.dto.response.TransactionResponse;

import java.util.List;

public interface AccountService {

    AccountResponse createAccount(
            AccountRequest request
    );

    List<AccountResponse> getAccounts();

    AccountResponse deposit(
            String accountNumber,
            Double amount
    );

    AccountResponse withdraw(
            String accountNumber,
            Double amount
    );

    TransactionResponse transfer(
            TransferRequest request
    );

    List<TransactionResponse> getTransactions();
}