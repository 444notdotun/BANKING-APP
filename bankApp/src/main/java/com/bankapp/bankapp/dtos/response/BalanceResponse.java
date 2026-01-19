package com.bankapp.bankapp.dtos.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BalanceResponse {
    private String message;
    private BigDecimal balance;
}
