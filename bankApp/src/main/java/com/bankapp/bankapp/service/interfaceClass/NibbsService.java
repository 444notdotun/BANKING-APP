package com.bankapp.bankapp.service.interfaceClass;

import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;

public interface NibbsService {
    InquireBvnResponse createBvn(InquireBvnRequest inquireBvnRequest);
    InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest);
    void clear();
}
