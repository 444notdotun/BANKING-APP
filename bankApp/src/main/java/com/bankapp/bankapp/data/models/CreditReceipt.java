package com.bankapp.bankapp.data.models;

import lombok.Data;

import java.math.BigDecimal;


public class CreditReceipt extends Transaction{
    public CreditReceipt(String senderBank, String senderAccountNumber, BigDecimal amount) {
        super(senderBank, senderAccountNumber, amount);
        this.setTransactionType(TransactionType.CREDIT);
    }
}
