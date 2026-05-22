package com.uday.securebankingsystem.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private String fromAccount;

    private String toAccount;

    private BigDecimal amount;

    private LocalDateTime timestamp;
}