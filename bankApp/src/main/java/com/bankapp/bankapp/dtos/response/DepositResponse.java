package com.bankapp.bankapp.dtos.response;

import com.bankapp.bankapp.data.models.Transaction;
import lombok.Data;

@Data
public class DepositResponse {
    private Transaction transaction;
    private String message;
}
