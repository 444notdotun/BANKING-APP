package com.bankapp.bankapp.data.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class User {
    @Id
    private String id;
    @JsonIgnore
    private String password;
    private String email;


    public User(String password,String email) {
        this.password =password;
        this.email = email;

    }


}
