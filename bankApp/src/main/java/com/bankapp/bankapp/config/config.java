package com.bankapp.bankapp.config;

import com.bankapp.bankapp.data.models.*;
import com.bankapp.bankapp.data.repository.AdminRepo;
import com.bankapp.bankapp.data.repository.CbnAdminRepo;
import com.bankapp.bankapp.data.repository.CbnRepository;
import com.bankapp.bankapp.dtos.request.CreateBankRequest;
import com.bankapp.bankapp.service.interfaceClass.CbnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;


@Configuration
@Profile("!test")
public class config implements CommandLineRunner {
    @Autowired
    CbnAdminRepo  cbnAdminRepo;
    @Autowired
    CbnRepository  cbnRepository;
    @Autowired
    CbnService  cbnService;
    @Autowired
    AdminRepo adminRepo;
    CreateBankRequest  createBankRequest;
    BankAdmin bankAdmin;
    CbnAdmin   cbnAdmin;
@Transactional
    @Override
    public void run(String... args) throws Exception {
    createBankRequest = new CreateBankRequest();
        Cbn cbn = Cbn.getInstance();
        Nibss nibss = Nibss.getInstance();
        cbn.setNibss(nibss);
        cbnRepository.save(cbn);
        cbnAdmin = new CbnAdmin("0000","cbn@gmail.com");
        cbnAdminRepo.save(cbnAdmin);
        for(BankDetails bankDetails : BankDetails.values()) {
            createBankRequest.setBankCode(bankDetails.getCode());
            createBankRequest.setBankName(bankDetails.name());
            createBankRequest.setBankCount(bankDetails.getBankCount());
            cbnService.createBank(createBankRequest);
            bankAdmin = new BankAdmin("password"+bankDetails.getBankCount(),bankDetails.name()+"@gmail.com");
            adminRepo.save(bankAdmin);
        }


    }
}
