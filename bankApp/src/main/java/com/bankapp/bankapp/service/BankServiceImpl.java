package com.bankapp.bankapp.service;

import com.bankapp.bankapp.data.models.*;
import com.bankapp.bankapp.data.repository.BankRepo;
import com.bankapp.bankapp.data.repository.CbnRepository;
import com.bankapp.bankapp.data.repository.CustomerRepository;
import com.bankapp.bankapp.dtos.request.CreateBankAccount;
import com.bankapp.bankapp.dtos.request.DepositRequest;
import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.request.RequestAtm;
import com.bankapp.bankapp.dtos.response.CreateBankAccountResponse;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.dtos.response.RequestAtmCardResponse;
import com.bankapp.bankapp.exception.ValidateAccountException;
import com.bankapp.bankapp.exception.ValidateBankException;
import com.bankapp.bankapp.exception.ValidateBvnException;
import com.bankapp.bankapp.service.interfaceClass.BankService;
import com.bankapp.bankapp.service.interfaceClass.NibbsService;
import com.bankapp.bankapp.utils.Mapper;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class BankServiceImpl implements BankService {
@Autowired
    BankRepo bankRepo;
@Autowired
NibbsService nibbsService;
@Autowired
    CbnRepository cbnRepository;
@Autowired
    PasswordEncoder  passwordEncoder;
@Autowired
    CustomerRepository customerRepository;


    @Transactional
    @Override
    public CreateBankAccountResponse createBankAccount(CreateBankAccount createBankAccount) {
        checkAccount(createBankAccount);
        validateBank(createBankAccount.getBankName());
        String accountNumber = generateAccountNumber(createBankAccount.getBankName());
        Customer customer = customerRepository.findByPhoneNumber(createBankAccount.getPhoneNumber());
       validatePhoneNumber( customer.getPhoneNumber());
        createBankAccount.setPin(passwordEncoder.encode(createBankAccount.getPin()));
        Bank bank = bankRepo.findBankByBankName(createBankAccount.getBankName()).get();
        validateBvn(createBankAccount);
        Account account = Mapper.mapRequestToAccount(createBankAccount);
        account.setAccountNumber(accountNumber);
        bank.getAccounts().put(account.getAccountNumber(), account);
        customer.getAccounts().put(account.getAccountNumber(), account);
        customerRepository.save(customer);
        saveToRepo(bank);
        return Mapper.mapAccountToResponse(account);
    }

    @Override
    public InquireBvnResponse enRollCustomer(InquireBvnRequest inquireBvnRequest) {
        return nibbsService.createBvn(inquireBvnRequest);
    }

    @Override
    public InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest) {
        return nibbsService.fetchBvn(inquireBvnRequest);
    }

    @Override
    public RequestAtmCardResponse IssueAtmCard(RequestAtm requestAtm) {
        requestAtm.setPassword(passwordEncoder.encode(requestAtm.getPassword()));
        validateBank(requestAtm.getBankName());
        Bank bank=validateAccount(requestAtm);
        AtmCard atmCard = getAtmCard(requestAtm, bank);
        return Mapper.mapResponseToAtmCard(atmCard);
    }

    private  AtmCard getAtmCard(RequestAtm requestAtm, Bank bank) {
        Account account = bank.getAccounts().get(requestAtm.getAccountNumber());
        Customer customer = customerRepository.findCustomerByBvn(account.getBvn());
        AtmCard atmCard=setUpAtmCard(requestAtm);
        customer.getAtmCards().put(account.getBankName(), atmCard);
        customerRepository.save(customer);
        account.setAtmCard(atmCard);
        bank.getAccounts().replace(requestAtm.getAccountNumber(), account);
        bank.getAtmCards().add(atmCard);
        saveToRepo(bank);
        return atmCard;
    }

    private AtmCard setUpAtmCard(RequestAtm  requestAtm) {
        AtmCard atmCard = new AtmCard(requestAtm.getPassword(), requestAtm.getAccountNumber());
        atmCard.setCardDigit(generateAtmDigit());
        return atmCard;
    }


    private void validateBank(String name){
        if(bankRepo.findBankByBankName(name).isEmpty()){
            throw new ValidateBankException("BANK DOES NOT EXIST");
        }
    }

    private void validateBvn(CreateBankAccount createBankAccount){
    if(!cbnRepository.findFirstBy().getNibss().getBvns().containsKey(createBankAccount.getPhoneNumber())){
        throw new ValidateBvnException("INVALID BVN NUMBER");
    }
    }
    private String generateAccountNumber(String bankName) {
        Bank bank = bankRepo.findBankByBankName(bankName).get();
        bank.setBankCount(bank.getBankCount()+1);
        String bankCount =String.format("%09d",bank.getBankCount());
        String bankSerial = bank.getBankCode()+bankCount;
        char[] newSerial= bankSerial.toCharArray();
        int sum = (newSerial[0]-'0')*3+(newSerial[1]-'0')*7+(newSerial[2]-'0')*3+(newSerial[3]-'0')*3+
                (newSerial[4]-'0')*7+(newSerial[5]-'0')*3+(newSerial[6]-'0')*3
                +(newSerial[7]-'0')*7+(newSerial[8]-'0')*3+(newSerial[9]-'0')*3+(newSerial[10]-'0')*7+
                (newSerial[11]-'0')*3;
        sum %= 10;
        int newSum=10-sum;
        if (sum == 10){
            return bankSerial+0;
        }
        bankRepo.save(bank);
        return  bankCount+newSum;
    }
    private void validatePhoneNumber(String phoneNumber) {
        Boolean exist = customerRepository.existsUserByPhoneNumber(phoneNumber);
        if(exist==null||!exist) {
            throw new ValidateBvnException("PHONE NUMBER DOES NOT EXIST");
        }
    }

    private void saveToRepo(Bank bank){
        bankRepo.save(bank);
       Cbn cbn= cbnRepository.findFirstBy();
       cbn.getBanks().replace(bank.getBankName(), bank);
       cbnRepository.save(cbn);

    }

    private void checkAccount(CreateBankAccount createBankAccount){
        if(bankRepo.findBankByBankName(createBankAccount.getBankName()).get().getAccounts().containsKey(createBankAccount.getPhoneNumber())){
            throw new ValidateAccountException("YOU ALREADY HAVE AN ACCOUNT WITH THIS BANK");
        }
    }

    private Bank validateAccount(RequestAtm depositRequest) {
        Bank bank = bankRepo.findBankByBankName(depositRequest.getBankName()).get();
        if(!bank.getAccounts().containsKey(depositRequest.getAccountNumber())){
            throw new ValidateAccountException("invalid account number");
        }
        return bank;
    }

    private String generateAtmDigit(){
        SecureRandom secureRandom =  new SecureRandom();
        return String.valueOf(secureRandom.nextLong(999999999,1999999999));
    }

}
