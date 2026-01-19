package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.request.SignUpRequest;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.dtos.response.SignUpResponse;


public interface CustomerService {
    SignUpResponse signUp(SignUpRequest signUpRequest);
    InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest);
}
