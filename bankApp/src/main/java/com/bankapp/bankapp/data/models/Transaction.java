package com.bankapp.bankapp.data.models;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class Transaction {
    private LocalDateTime timeStamp;
    private BigDecimal amount;
    private String senderName;
    private String senderBank;
    private String senderAccountNumber;
    private String narrative;
    private TransactionType  transactionType;

    public Transaction(String senderBank, String senderAccountNumber,BigDecimal amount){
        this.senderBank= senderBank;
        this.senderAccountNumber = senderAccountNumber;
        this.timeStamp = LocalDateTime.now();
        this.amount = amount;
    }
}
