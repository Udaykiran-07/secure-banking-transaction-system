package com.uday.securebankingsystem.controller;

import com.uday.securebankingsystem.dto.response.TransactionResponse;
import com.uday.securebankingsystem.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final AccountService accountService;

    @GetMapping
    public List<TransactionResponse> getTransactions() {
        return accountService.getTransactions();
    }
}