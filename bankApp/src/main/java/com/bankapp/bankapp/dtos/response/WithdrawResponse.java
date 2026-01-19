package com.bankapp.bankapp.dtos.response;

import com.bankapp.bankapp.data.models.Transaction;
import lombok.Data;

@Data
public class WithdrawResponse {
    private Transaction transaction;
    private String message;
}
