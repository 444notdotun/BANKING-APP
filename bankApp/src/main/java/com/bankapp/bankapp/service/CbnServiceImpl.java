package com.bankapp.bankapp.service;

import com.bankapp.bankapp.data.models.Cbn;
import com.bankapp.bankapp.data.repository.BankRepo;
import com.bankapp.bankapp.data.repository.CbnRepository;
import com.bankapp.bankapp.dtos.request.CreateBankRequest;
import com.bankapp.bankapp.dtos.response.CreateBankResponse;
import com.bankapp.bankapp.service.interfaceClass.CbnService;
import com.bankapp.bankapp.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CbnServiceImpl implements CbnService {

    @Autowired
    BankRepo  bankRepo;
    @Autowired
    CbnRepository  cbnRepo;
    @Transactional
    @Override
    public CreateBankResponse createBank(CreateBankRequest createBankRequest) {
        CreateBankResponse  createBankResponse= Mapper.mapBankToCreateBankRequest(createBankRequest);
        Cbn cbn =cbnRepo.findFirstBy();
        cbn.getBanks().put(createBankResponse.getBank().getBankName(), createBankResponse.getBank());
        bankRepo.save(createBankResponse.getBank());
        cbnRepo.save(cbn);
         return   createBankResponse;
    }
}
