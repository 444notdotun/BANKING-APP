package com.bankapp.bankapp.dtos.response;

import lombok.Data;

@Data
public class CreateBankAccountResponse {
    private String message;
    private String accountNumber;
}
