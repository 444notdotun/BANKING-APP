package com.bankapp.bankapp.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SignUpRequest {
    @NotNull(message = "value should not be empty")
    private String name;
    @Min(value = 11)
    private String phoneNumber;
    @Min(value = 6, message = "can not be less than 6")
    private String password;
    @Email(message = "enter a valid email")
    private String email;

}
