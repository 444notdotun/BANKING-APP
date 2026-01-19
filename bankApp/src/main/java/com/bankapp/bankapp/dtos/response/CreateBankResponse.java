package com.bankapp.bankapp.dtos.response;

import com.bankapp.bankapp.data.models.Bank;
import lombok.Data;

@Data
public class CreateBankResponse {
    private Bank bank;
    private String message;
}
