package com.bankapp.bankapp.utils;

import com.bankapp.bankapp.data.models.*;
import com.bankapp.bankapp.dtos.request.*;
import com.bankapp.bankapp.dtos.response.*;

import java.math.BigDecimal;

public class Mapper {

   public static CreateBankResponse  mapBankToCreateBankRequest(CreateBankRequest createBankRequest) {
        Bank bank = new  Bank(createBankRequest.getBankName(),createBankRequest.getBankCode(),createBankRequest.getBankCount());
        CreateBankResponse createBankResponse = new CreateBankResponse();
        createBankResponse.setBank(bank);
        createBankResponse.setMessage("bank created successfully");
        return createBankResponse;
   }
   public static Customer mapRequestToCustomer(SignUpRequest signUpRequest) {
       return new Customer(signUpRequest.getPassword(),signUpRequest.getEmail(),signUpRequest.getPhoneNumber(),signUpRequest.getName());
   }

   public static Account mapRequestToAccount(CreateBankAccount createBankAccount) {
       return new Account(createBankAccount.getPin(),createBankAccount.getAccountName(),
               createBankAccount.getPhoneNumber(),createBankAccount.getEmail(),
               createBankAccount.getBvn(),createBankAccount.getBankName());
   }

   public static CreateBankAccountResponse mapAccountToResponse(Account account) {
       CreateBankAccountResponse  createBankAccountResponse = new CreateBankAccountResponse();
       createBankAccountResponse.setAccountNumber(account.getAccountNumber());
       createBankAccountResponse.setMessage("account created successfully");
       return  createBankAccountResponse;
   }

   public static Transaction mapDepositRequestToTransaction(DepositRequest depositRequest) {
       return new CreditReceipt(depositRequest.getBankName(),depositRequest.getAccountNumber(), BigDecimal.valueOf(depositRequest.getAmount()));
   }
   public  static DepositResponse mapTransactionToCreditResponse(Transaction transaction){
       DepositResponse  depositResponse = new DepositResponse();
       depositResponse.setTransaction(transaction);
       depositResponse.setMessage("deposited successfully");
       return depositResponse;
   }

    public static Transaction mapTransactionToDebitRecepit(WithdrawRequest withdrawRequest) {
        return new DebitReceipt(withdrawRequest.getBankName(),withdrawRequest.getAccountNumber(), BigDecimal.valueOf(withdrawRequest.getAmount()));
    }

    public  static WithdrawResponse mapTransactionToWithdrawResponse(Transaction transaction){
        WithdrawResponse  withdrawResponse = new WithdrawResponse();
        withdrawResponse.setTransaction(transaction);
        withdrawResponse.setMessage("withdrew successfully");
        return withdrawResponse;
    }

    public static WithdrawRequest mapTransferOfSameBankRequestToWithdrawRequest(TransferRequest transferRequest) {
       WithdrawRequest  withdrawRequest = new WithdrawRequest();
       withdrawRequest.setBankName(transferRequest.getSenderBankName());
       withdrawRequest.setPassword(transferRequest.getSenderPassword());
       withdrawRequest.setAccountNumber(transferRequest.getSenderAccountNumber());
       withdrawRequest.setAmount(transferRequest.getAmount());
       return withdrawRequest;
    }

    public static DepositRequest mapTransferOfSameBankResponseToDepositRequest(TransferRequest transferRequest) {
       DepositRequest  depositRequest = new DepositRequest();
       depositRequest.setBankName(transferRequest.getReceiverBankName());
       depositRequest.setAccountNumber(transferRequest.getReceiverAccountNumber());
       depositRequest.setAmount(transferRequest.getAmount());
       return depositRequest;
    }

    public static BalanceResponse mapBalanceToBalanceRequest(Account account) {
       BalanceResponse balanceResponse = new BalanceResponse();
       balanceResponse.setBalance(account.getBalance());
       return balanceResponse;
    }

    public static RequestAtmCardResponse mapResponseToAtmCard(AtmCard atmCard) {
       RequestAtmCardResponse requestAtmCardResponse = new RequestAtmCardResponse();
       requestAtmCardResponse.setCard(atmCard);
       requestAtmCardResponse.setMessage("atm card created successfully");
    return requestAtmCardResponse;
    }
}
