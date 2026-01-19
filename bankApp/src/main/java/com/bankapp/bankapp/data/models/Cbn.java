package com.bankapp.bankapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.HashMap;
import java.util.Map;
@Document
@Data
public class Cbn {
    @Id
    private String id;
    private Map<String ,Bank> banks;
    private Nibss nibss;

    private static Cbn instance;
    private Cbn(){
        this.banks = new HashMap<>();
    }
    public static Cbn getInstance(){
        if(instance==null){
            instance = new Cbn();
        }
        return instance;
    }
}
