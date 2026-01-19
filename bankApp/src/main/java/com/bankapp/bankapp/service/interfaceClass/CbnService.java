package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.CreateBankRequest;
import com.bankapp.bankapp.dtos.response.CreateBankResponse;

public interface CbnService {
    CreateBankResponse createBank(CreateBankRequest createBankRequest);
}
