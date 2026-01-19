package com.bankapp.bankapp.dtos.request;

import lombok.Data;

@Data
public class ShowTransactionRequest {
    private String bankName;
    private String password;
    private String accountNumber;
}

