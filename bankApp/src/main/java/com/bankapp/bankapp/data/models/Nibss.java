package com.bankapp.bankapp.data.models;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Data
public class Nibss {
    private int count;
    private List<Transaction> transactions;
    private Map<String, String> bvns;
    private static Nibss instance;
    private Nibss(){
        transactions = new ArrayList<>();
        bvns = new HashMap<>();
        count = 540;
    }

    public static Nibss getInstance(){
        if(instance == null){
            instance = new Nibss();
        }
        return instance;
    }
}
