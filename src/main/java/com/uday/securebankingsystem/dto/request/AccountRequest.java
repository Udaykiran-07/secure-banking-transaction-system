package com.uday.securebankingsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountRequest {

    @NotBlank(message = "Account number required")
    private String accountNumber;

    @NotNull(message = "Balance required")
    private BigDecimal balance;
}