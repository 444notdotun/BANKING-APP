package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.CreateBankAccount;
import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.request.RequestAtm;
import com.bankapp.bankapp.dtos.response.CreateBankAccountResponse;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.dtos.response.RequestAtmCardResponse;

public interface BankService {
    CreateBankAccountResponse createBankAccount(CreateBankAccount createBankAccount);
    InquireBvnResponse enRollCustomer(InquireBvnRequest inquireBvnRequest);
    InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest);
    RequestAtmCardResponse IssueAtmCard(RequestAtm requestAtm);

}
