package com.bankapp.bankapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.TypeAlias;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class Customer extends User{
    private String name;
    private  String bvn;
    private String phoneNumber;
    private Map<String ,Account> accounts;
    private Map<String , AtmCard>  atmCards;
    private Roles role;

    public Customer(String password, String email,String phoneNumber,String name) {
        super(password, email);
        this.phoneNumber = phoneNumber;
        this.accounts = new HashMap<>();
        this.name = name;
        this.role = Roles.CUSTOMER;
        this.atmCards = new HashMap<>();
    }
}
