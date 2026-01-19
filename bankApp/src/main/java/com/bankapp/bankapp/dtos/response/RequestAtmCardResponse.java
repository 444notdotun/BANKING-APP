package com.bankapp.bankapp.dtos.response;

import com.bankapp.bankapp.data.models.AtmCard;
import lombok.Data;

@Data
public class RequestAtmCardResponse {
    private AtmCard card;
    private String message;
}
