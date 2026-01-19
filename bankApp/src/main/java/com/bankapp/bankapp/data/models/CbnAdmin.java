package com.bankapp.bankapp.data.models;

import lombok.Data;
import org.springframework.data.annotation.TypeAlias;
import org.springframework.data.mongodb.core.mapping.Document;
@Data
@Document
@TypeAlias("cbnadmin")
public class CbnAdmin extends User{
    private Roles role;
    public CbnAdmin(String password, String email) {
        super(password, email);
        this.role = Roles.CBNADMIN;
    }

}
