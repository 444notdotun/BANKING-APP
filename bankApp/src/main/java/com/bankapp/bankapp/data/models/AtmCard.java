package com.bankapp.bankapp.data.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

@Data
public class AtmCard {
    private String cardDigit;
    @JsonIgnore
    private String pin;
    private Account account;

    public AtmCard(String pin,Account account){
        this.account = account;
        this.pin=pin;
    }


}
