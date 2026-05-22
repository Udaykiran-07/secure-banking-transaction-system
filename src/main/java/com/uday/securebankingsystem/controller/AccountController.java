package com.uday.securebankingsystem.controller;

import com.uday.securebankingsystem.dto.request.AccountRequest;
import com.uday.securebankingsystem.dto.request.TransferRequest;
import com.uday.securebankingsystem.dto.response.AccountResponse;
import com.uday.securebankingsystem.dto.response.TransactionResponse;
import com.uday.securebankingsystem.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public AccountResponse createAccount(
            @Valid
            @RequestBody AccountRequest request){

        return accountService.createAccount(request);
    }

    @GetMapping
    public List<AccountResponse> getAccounts() {

        return accountService.getAccounts();
    }

    @PostMapping("/deposit")
    public AccountResponse deposit(

            @RequestParam String accountNumber,
            @RequestParam Double amount) {

        return accountService.deposit(
                accountNumber,
                amount
        );
    }

    @PostMapping("/withdraw")
    public AccountResponse withdraw(

            @RequestParam String accountNumber,
            @RequestParam Double amount) {

        return accountService.withdraw(
                accountNumber,
                amount
        );
    }

    @PostMapping("/transfer")
    public TransactionResponse transfer(
            @RequestBody TransferRequest request) {

        return accountService.transfer(request);
    }

    @GetMapping("/transactions")
    public List<TransactionResponse> getTransactions(){

        return accountService.getTransactions();
    }
}