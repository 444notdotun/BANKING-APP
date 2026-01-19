package com.bankapp.bankapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Data
@Document
public class Bank {
    @Id
    private String id;
    private String bankName;
    private LocalDate createdDate;
    private String bankCode;
    private Map<String,Account> accounts;
    private List<AtmCard> atmCards;
    private int bankCount ;

    public Bank(String bankName,String bankCode,int bankCount){
        this.bankName = bankName;
        this.bankCode = bankCode;
        this.bankCount = bankCount;
        this.accounts = new HashMap<>();
        this.atmCards = new ArrayList<>();
        this.createdDate = LocalDate.now();
    }

}
