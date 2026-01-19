package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.BalanceRequest;
import com.bankapp.bankapp.dtos.request.DepositRequest;
import com.bankapp.bankapp.dtos.request.TransferRequest;
import com.bankapp.bankapp.dtos.request.WithdrawRequest;
import com.bankapp.bankapp.dtos.response.*;

public interface AccountService {
    TransferResponse transfer (TransferRequest transferRequest);
    DepositResponse deposit(DepositRequest depositRequest);
    WithdrawResponse withdraw(WithdrawRequest withdrawRequest);
    BalanceResponse getBalance(BalanceRequest balanaceRequest);
}
