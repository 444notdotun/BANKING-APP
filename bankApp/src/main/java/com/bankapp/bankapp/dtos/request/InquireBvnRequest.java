package com.bankapp.bankapp.dtos.request;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class InquireBvnRequest {
    @Min(value = 11)
    private String phoneNumber;

    private String Email;
}
