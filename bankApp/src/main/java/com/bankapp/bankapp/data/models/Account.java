package com.bankapp.bankapp.data.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
@Data
public class Account {
    @JsonIgnore
private String pin;
private String accountName;
private String phoneNumber;
private String email;
private String bvn;
private BigDecimal balance;
private List<Transaction> transactions;
private AtmCard atmCard;
private String bankName;
private String accountNumber;

public Account(String pin,String accountName,String phoneNumber, String email, String  bvn ,String bankName){
    this.accountName = accountName;
    this.balance = BigDecimal.valueOf(0);
    this.bvn=bvn;
    this.pin= pin;
    this.phoneNumber = phoneNumber;
    this.email = email;
    this.transactions = new ArrayList<>();
    this.bankName=bankName;
}

}
