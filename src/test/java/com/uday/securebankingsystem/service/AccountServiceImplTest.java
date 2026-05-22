package com.uday.securebankingsystem.service;

import com.uday.securebankingsystem.dto.request.AccountRequest;
import com.uday.securebankingsystem.dto.response.AccountResponse;
import com.uday.securebankingsystem.entity.Account;
import com.uday.securebankingsystem.repository.AccountRepository;
import com.uday.securebankingsystem.repository.AuditLogRepository;
import com.uday.securebankingsystem.repository.TransactionRepository;
import com.uday.securebankingsystem.service.impl.AccountServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AuditLogRepository auditLogRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createAccount_ShouldReturnAccount() {

        AccountRequest request =
                new AccountRequest();

        request.setAccountNumber(
                "ACC1001"
        );

        request.setBalance(
                BigDecimal.valueOf(5000)
        );

        Account account =
                new Account();

        account.setId(1L);

        account.setAccountNumber(
                "ACC1001"
        );

        account.setBalance(
                BigDecimal.valueOf(5000)
        );

        when(accountRepository.save(any(Account.class)))
                .thenReturn(account);

        AccountResponse response =
                accountService.createAccount(
                        request
                );

        assertEquals(
                "ACC1001",
                response.getAccountNumber()
        );

        assertEquals(
                BigDecimal.valueOf(5000),
                response.getBalance()
        );
    }

    @Test
    void getAccounts_ShouldReturnList() {

        when(accountRepository.findAll())
                .thenReturn(
                        java.util.List.of(
                                Account.builder()
                                        .id(1L)
                                        .accountNumber("ACC1001")
                                        .balance(
                                                BigDecimal.valueOf(
                                                        5000
                                                )
                                        )
                                        .build()
                        )
                );

        assertEquals(
                1,
                accountService.getAccounts()
                        .size()
        );
    }
}