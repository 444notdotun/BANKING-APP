package com.bankapp.bankapp.data.models;

import lombok.Data;

import java.math.BigDecimal;


public class DebitReceipt extends Transaction {
    public DebitReceipt(String senderBank, String senderAccountNumber, BigDecimal amount) {
        super(senderBank, senderAccountNumber, amount);
        this.setTransactionType(TransactionType.DEBIT);
    }
}
