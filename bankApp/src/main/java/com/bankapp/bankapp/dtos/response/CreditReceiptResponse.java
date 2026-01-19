package com.bankapp.bankapp.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class CreditReceiptResponse {
    private String id;
    private BigDecimal Amount;
    private String accountNumber;
    private String accountName;
    private String status;
}
