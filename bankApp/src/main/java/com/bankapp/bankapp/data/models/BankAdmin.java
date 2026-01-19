package com.bankapp.bankapp.data.models;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
@Data
@Document
public class BankAdmin extends User{
    private Roles role;
    public BankAdmin(String password, String email) {
        super(password, email);
        this.role = Roles.BANKADMIN;

    }
}
