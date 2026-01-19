package com.bankapp.bankapp.dtos.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateBankRequest {
@NotNull(message = "bankName can not be empty")
    private String bankName;
@Min(value = 3,message ="can not exceed 3 digits" )
    private String bankCode;
    @Min(value = 3,message ="can not exceed 3 digits" )
    private int bankCount;
}
