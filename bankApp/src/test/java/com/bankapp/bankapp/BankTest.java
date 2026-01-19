package com.bankapp.bankapp;

import com.bankapp.bankapp.data.models.Account;
import com.bankapp.bankapp.data.models.Customer;
import com.bankapp.bankapp.data.repository.BankRepo;
import com.bankapp.bankapp.data.repository.CustomerRepository;
import com.bankapp.bankapp.dtos.request.*;
import com.bankapp.bankapp.dtos.response.CreateBankAccountResponse;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.dtos.response.RequestAtmCardResponse;
import com.bankapp.bankapp.dtos.response.SignUpResponse;
import com.bankapp.bankapp.exception.ValidateAccountException;
import com.bankapp.bankapp.exception.ValidateBvnException;
import com.bankapp.bankapp.service.interfaceClass.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@ActiveProfiles("test")
public class BankTest {
    @Autowired
    CbnService cbnService;
    @Autowired
    BankRepo bankRepo;
    @Autowired
    BankService bankService;
    @Autowired
    CustomerRepository  customerRepo;
    @Autowired
    NibbsService nibbsService;
    @Autowired
    AccountService  accountService;




    CreateBankRequest  createBankRequest;
    @Autowired
    CustomerService customerService;
    @Autowired
    CustomerRepository customerRepository;
   SignUpRequest signUpRequest;
   SignUpRequest signUpRequest1;
   String bank;
   InquireBvnRequest inquireBvnRequest;
   InquireBvnRequest inquireBvnRequest1;
   CreateBankAccount createBankAccount;
   CreateBankAccountResponse  createBankAccountResponse;
   SignUpResponse signUpResponse;
   DepositRequest depositRequest;
   WithdrawRequest withdrawRequest;
   CreateBankAccountResponse createBankAccountResponse1;
   TransferRequest tRequest;
   BalanceRequest balanceRequest;
   RequestAtm requestAtm;


    @BeforeEach
    public void setUp() {
        createBankRequest = new CreateBankRequest();
        createBankRequest.setBankCount(564);
        createBankRequest.setBankName("BankName");
        createBankRequest.setBankCode("245");
        signUpRequest = new SignUpRequest();
        signUpRequest.setEmail("ade@gmail.com");
        signUpRequest.setPassword("password");
        signUpRequest.setName("notdotun");
        signUpRequest.setPhoneNumber("08146578932");
        bank=cbnService.createBank(createBankRequest).getBank().getBankName();
        inquireBvnRequest = new InquireBvnRequest();
        inquireBvnRequest.setPhoneNumber("08146578932");
        customerRepo.deleteAll();
        signUpRequest1= new SignUpRequest();
        signUpRequest1.setEmail("ade2@gmail.com");
        signUpRequest1.setPassword("password");
        signUpRequest1.setName("notdotun2");
        signUpRequest1.setPhoneNumber("08146578933");
        inquireBvnRequest1 = new InquireBvnRequest();
        inquireBvnRequest1.setPhoneNumber(signUpRequest1.getPhoneNumber());
        customerRepository.deleteAll();
        nibbsService.clear();
        createBankAccount=new CreateBankAccount();
        createBankAccount.setBankName("FIRSTBANK");
        createBankAccount.setPin("123456");
        createBankAccount.setAccountName("notdotun");
        createBankAccount.setEmail("ade@gmail.com");
        createBankAccount.setPhoneNumber( signUpRequest.getPhoneNumber());
       signUpResponse = customerService.signUp(signUpRequest);
       depositRequest  = new DepositRequest();
       depositRequest.setAmount(4000);
       depositRequest.setDescription("deposit");
       withdrawRequest = new WithdrawRequest();
       withdrawRequest.setAmount(1000);
       withdrawRequest.setBankName("FIRSTBANK");
       depositRequest.setBankName("FIRSTBANK");
       tRequest= new TransferRequest();
       tRequest.setAmount(1000);
       tRequest.setSenderBankName("FIRSTBANK");
       tRequest.setReceiverBankName("FCMB");
       tRequest.setSenderPassword("123456");
       balanceRequest = new BalanceRequest();
       balanceRequest.setBankName("FIRSTBANK");
       balanceRequest.setPassword(tRequest.getSenderPassword());
       requestAtm = new RequestAtm();
       requestAtm.setBankName("FCMB");
       requestAtm.setPassword("1001");






    }

    @AfterEach
    public void tearDown() {
       bankRepo.delete(bankRepo.findBankByBankName(createBankRequest.getBankName()).get());
    }

    @Test
    public  void CbnAdminCanCreateBank(){
      assertEquals("BankName",bank);
      assertTrue(bankRepo.findBankByBankName(createBankRequest.getBankName()).isPresent());
    }

    @Test
    public void customerCanBeCreated(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
    }

    @Test
    public void BankCanEnrollBvnForNewCustomer(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
            assertEquals("Success",bankService.enRollCustomer(inquireBvnRequest).getMessage());
    }
    @Test
    public void BvnCanNotBeEnrolledIfNotAUser(){
        inquireBvnRequest.setPhoneNumber("081345675658");
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
    }
    @Test
    public void UserCanNotBeEnrolledMultipleTimes(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        assertEquals("Success",bankService.enRollCustomer(inquireBvnRequest).getMessage());
    }
    @Test
    public void UserCanRecoverBvn(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertEquals(bvn.getBvn(),bankService.fetchBvn(inquireBvnRequest).getBvn());
    }
    @Test
    public void UserCannotCreateBvnFromRecoverEndpoint(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.fetchBvn(inquireBvnRequest));
    }

    @Test
    public  void bankCanCreateAccount(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
        createBankAccount.setBvn(bvn.getBvn());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        assertEquals("account created successfully",createBankAccountResponse.getMessage());
        assertEquals("welcome your user profile has been created",customerService.signUp(signUpRequest1).getMessage());
        InquireBvnResponse bvn1 = bankService.enRollCustomer(inquireBvnRequest1);
        assertEquals("Success",bvn1.getMessage());
        createBankAccount.setBvn(bvn1.getBvn());
        createBankAccount.setPhoneNumber(signUpRequest1.getPhoneNumber());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        assertEquals("account created successfully",createBankAccountResponse.getMessage());
    }

    @Test
    public void accountCAnDeposit(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
        createBankAccount.setBvn(bvn.getBvn());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        depositRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        assertEquals("deposited successfully",accountService.deposit(depositRequest).getMessage());

    }

    @Test
    public void accountCAnWithdraw(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
        createBankAccount.setBvn(bvn.getBvn());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        depositRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        assertEquals("deposited successfully",accountService.deposit(depositRequest).getMessage());
withdrawRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        withdrawRequest.setPassword("123456");
        assertEquals("withdrew successfully",accountService.withdraw(withdrawRequest).getMessage());

    }

    @Test
    public void accountCAnNotWithdrawBelowAccountBalance(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
        createBankAccount.setBvn(bvn.getBvn());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        depositRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        assertEquals("deposited successfully",accountService.deposit(depositRequest).getMessage());
        withdrawRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        withdrawRequest.setPassword("123456");
        withdrawRequest.setAmount(10000);
        assertThrows(ValidateAccountException.class,()->accountService.withdraw(withdrawRequest));

    }

    @Test
    public void accountCanTransferToAnotherAccount(){
        assertEquals("welcome your user profile has been created",signUpResponse.getMessage());
        InquireBvnResponse bvn = bankService.enRollCustomer(inquireBvnRequest);
        assertEquals("Success",bvn.getMessage());
        assertThrows(ValidateBvnException.class,()->bankService.enRollCustomer(inquireBvnRequest));
        createBankAccount.setBvn(bvn.getBvn());
        createBankAccountResponse = bankService.createBankAccount(createBankAccount);
        depositRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        assertEquals("deposited successfully",accountService.deposit(depositRequest).getMessage());
        withdrawRequest.setAccountNumber(createBankAccountResponse.getAccountNumber());
        withdrawRequest.setPassword("123456");
        withdrawRequest.setAmount(10000);
        assertThrows(ValidateAccountException.class,()->accountService.withdraw(withdrawRequest));
        assertEquals("welcome your user profile has been created",customerService.signUp(signUpRequest1).getMessage());
        InquireBvnResponse bvn1 = bankService.enRollCustomer(inquireBvnRequest1);
        assertEquals("Success",bvn1.getMessage());
        createBankAccount.setBvn(bvn1.getBvn());
        createBankAccount.setPhoneNumber(signUpRequest1.getPhoneNumber());
        createBankAccount.setBankName("FCMB");
        createBankAccountResponse1 = bankService.createBankAccount(createBankAccount);
        assertEquals("account created successfully",createBankAccountResponse1.getMessage());
        tRequest.setSenderAccountNumber(createBankAccountResponse.getAccountNumber());
        tRequest.setReceiverAccountNumber(createBankAccountResponse1.getAccountNumber());
        assertEquals("Transfer Successful",accountService.transfer(tRequest).getMessage());
        balanceRequest.setAccountNumber(depositRequest.getAccountNumber());
        assertEquals(BigDecimal.valueOf(3000),accountService.getBalance(balanceRequest).getBalance());
    }

    @Test
    public void accountCAnRequestForAtmCard(){
        accountCanTransferToAnotherAccount();
        requestAtm.setAccountNumber(tRequest.getReceiverAccountNumber());
        RequestAtmCardResponse requestAtmCardResponse=accountService.requestAtmCard(requestAtm);
        assertEquals("atm card created successfully",requestAtmCardResponse.getMessage());

    }





}
