package com.bankapp.bankapp.service;

import com.bankapp.bankapp.data.models.*;
import com.bankapp.bankapp.data.repository.BankRepo;
import com.bankapp.bankapp.data.repository.CbnRepository;
import com.bankapp.bankapp.data.repository.CustomerRepository;
import com.bankapp.bankapp.dtos.request.*;
import com.bankapp.bankapp.dtos.response.*;
import com.bankapp.bankapp.exception.ValidateAccountException;
import com.bankapp.bankapp.exception.ValidateBankException;
import com.bankapp.bankapp.service.interfaceClass.AccountService;
import com.bankapp.bankapp.service.interfaceClass.BankService;
import com.bankapp.bankapp.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;



@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    BankRepo bankRepo;
    @Autowired
    CustomerRepository customerRepository;
    @Autowired
    CbnRepository cbnRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    BankService bankService;



@Transactional
    @Override
    public TransferResponse transfer(TransferRequest transferRequest) {
            DepositRequest depositRequest = Mapper.mapTransferOfSameBankResponseToDepositRequest(transferRequest);
            WithdrawRequest withdrawRequest = Mapper.mapTransferOfSameBankRequestToWithdrawRequest(transferRequest);
            withdraw(withdrawRequest);
            deposit(depositRequest);
            TransferResponse transferResponse = new TransferResponse();
            transferResponse.setMessage("Transfer Successful");
            return transferResponse;
    }
@Transactional
    @Override
    public DepositResponse deposit(DepositRequest depositRequest) {
        validateBank(depositRequest.getBankName());
        validateAccount(depositRequest);
        Bank bank=bankRepo.findBankByBankName(depositRequest.getBankName()).get();
        Account account=bank.getAccounts().get(depositRequest.getAccountNumber());
        updateReceiversAccount(account,depositRequest.getAmount());
        Transaction transaction = Mapper.mapDepositRequestToTransaction(depositRequest);
        DepositResponse depositResponse =Mapper.mapTransactionToCreditResponse(transaction);
        account.getTransactions().add((transaction));
        updateAccountOwner(account);
        bank.getAccounts().replace(account.getAccountNumber(),account);
        saveToRepo(bank);
        return depositResponse;
    }
@Transactional
    @Override
    public WithdrawResponse withdraw(WithdrawRequest withdrawRequest) {
        validateBank(withdrawRequest.getBankName());
        validateAccount(withdrawRequest);
        Bank bank =  bankRepo.findBankByBankName(withdrawRequest.getBankName()).get();
        Account account=bank.getAccounts().get(withdrawRequest.getAccountNumber());
        validatePassword(account,withdrawRequest.getPassword());
        validateWithdrawal(account,withdrawRequest.getAmount());
        updateSenderAccount(account,withdrawRequest.getAmount());
        Transaction transaction = Mapper.mapTransactionToDebitRecepit(withdrawRequest);
        WithdrawResponse withdrawResponse = Mapper.mapTransactionToWithdrawResponse(transaction);
        account.getTransactions().add((transaction));
        updateAccountOwner(account);
        bank.getAccounts().replace(account.getAccountNumber(),account);
        saveToRepo(bank);
        return  withdrawResponse;
    }

    @Override
    public BalanceResponse getBalance(BalanceRequest balanceRequest) {
        validateBank(balanceRequest.getBankName());
        validateAccount(balanceRequest);
        Account account=bankRepo.findBankByBankName(balanceRequest.getBankName()).
                get().getAccounts().get(balanceRequest.getAccountNumber());
        validatePassword(account,balanceRequest.getPassword());
        return Mapper.mapBalanceToBalanceRequest(account);
    }

    @Override
    public RequestAtmCardResponse requestAtmCard(RequestAtm requestAtm) {
       return bankService.IssueAtmCard(requestAtm);
    }

    @Override
    public String showAllTransaction(ShowTransactionRequest showTransactionRequest) {
        validateBank(showTransactionRequest.getBankName());
        validateAccount(showTransactionRequest);
        Bank bank=bankRepo.findBankByBankName(showTransactionRequest.getBankName()).get();
        Account account=bank.getAccounts().get(showTransactionRequest.getAccountNumber());
        return account.getTransactions().toString();
    }


    private void validateBank(String bank) {
        if(bankRepo.findBankByBankName(bank).isEmpty()){
            throw new ValidateBankException("BANK DOES NOT EXIST");
        };
    }
    private void updateReceiversAccount (Account account,int amount){
        account.setBalance(account.getBalance().add(BigDecimal.valueOf(amount)));
    }

//    private String generateTransactionId(){
//        return UUID.randomUUID().toString();
//    }

    private void saveToRepo(Bank bank){
        bankRepo.save(bank);
        Cbn cbn= cbnRepository.findFirstBy();
        cbn.getBanks().replace(bank.getBankName(), bank);
        cbnRepository.save(cbn);
    }
    private void validateAccount(DepositRequest depositRequest) {
        Bank bank = bankRepo.findBankByBankName(depositRequest.getBankName()).get();
        if(!bank.getAccounts().containsKey(depositRequest.getAccountNumber())){
            throw new ValidateAccountException("invalid account number");
        }
    }
    private void validateAccount(WithdrawRequest withdrawRequest) {
        Bank bank = bankRepo.findBankByBankName(withdrawRequest.getBankName()).get();
        if(!bank.getAccounts().containsKey(withdrawRequest.getAccountNumber())){
            throw new ValidateAccountException("invalid account number");
        }
    }
    private void validateAccount(BalanceRequest balanceRequest) {
        Bank bank = bankRepo.findBankByBankName(balanceRequest.getBankName()).get();
        if(!bank.getAccounts().containsKey(balanceRequest.getAccountNumber())){
            throw new ValidateAccountException("invalid account number");
        }
    }
    private void updateSenderAccount(Account account,int amount){
        account.setBalance(account.getBalance().subtract(BigDecimal.valueOf(amount)));
    }
    private void validateAccount(ShowTransactionRequest balanceRequest) {
        Bank bank = bankRepo.findBankByBankName(balanceRequest.getBankName()).get();
        if(!bank.getAccounts().containsKey(balanceRequest.getAccountNumber())){
            throw new ValidateAccountException("invalid account number");
        }
    }

    private void validatePassword(Account account, String password) {
        if(!passwordEncoder.matches(password,account.getPin())){
            throw new ValidateAccountException("invalid password");
        }
    }
    private void validateWithdrawal(Account account, int amount){
        if(BigDecimal.valueOf(amount).compareTo(account.getBalance())>0){
            throw new ValidateAccountException("insufficient funds");
        }
    }

    private void updateAccountOwner(Account account){
        Customer customer=customerRepository.findCustomerByBvn(account.getBvn());
        customer.getAccounts().replace(account.getAccountNumber(),account);
        customerRepository.save(customer);
    }
}
