package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.*;
import com.bankapp.bankapp.dtos.response.*;

public interface AccountService {
    TransferResponse transfer (TransferRequest transferRequest);
    DepositResponse deposit(DepositRequest depositRequest);
    WithdrawResponse withdraw(WithdrawRequest withdrawRequest);
    BalanceResponse getBalance(BalanceRequest balanaceRequest);
    RequestAtmCardResponse requestAtmCard(RequestAtm requestAtm);
    String  showAllTransaction(ShowTransactionRequest showTransactionRequest);
}
