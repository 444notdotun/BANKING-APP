package com.bankapp.bankapp.service;

import com.bankapp.bankapp.data.repository.CustomerRepository;
import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.request.SignUpRequest;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.dtos.response.SignUpResponse;
import com.bankapp.bankapp.service.interfaceClass.CustomerService;
import com.bankapp.bankapp.service.interfaceClass.NibbsService;
import com.bankapp.bankapp.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    CustomerRepository  customerRepository;

    @Autowired
    NibbsService nibbsService;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public SignUpResponse signUp(SignUpRequest signUpRequest) {
        signUpRequest.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        customerRepository.save(Mapper.mapRequestToCustomer(signUpRequest));
        SignUpResponse signUpResponse = new SignUpResponse();
        signUpResponse.setMessage("welcome your user profile has been created");
        return  signUpResponse;
    }

    @Override
    public InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest) {
        return nibbsService.fetchBvn(inquireBvnRequest);
    }


}
