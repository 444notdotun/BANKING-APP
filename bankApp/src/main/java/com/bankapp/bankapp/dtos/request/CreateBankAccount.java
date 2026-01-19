package com.bankapp.bankapp.dtos.request;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateBankAccount {
    @NotNull(message = "can not be empty")
    private String accountName;
    @Email(message = "enter valid  email")
    private String email;
    @Min(value = 6)
    private String pin;
    @NotNull(message = "can not be empty")
    private String bankName;
    @NotNull(message = "can not be empty")
    private String bvn;
    @Min(value = 11)
    private String phoneNumber;
}
