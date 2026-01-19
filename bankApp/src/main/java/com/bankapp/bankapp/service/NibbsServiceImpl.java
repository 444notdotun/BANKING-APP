package com.bankapp.bankapp.service;

import com.bankapp.bankapp.data.models.Cbn;
import com.bankapp.bankapp.data.models.Customer;
import com.bankapp.bankapp.data.models.Nibss;
import com.bankapp.bankapp.data.repository.CbnRepository;
import com.bankapp.bankapp.data.repository.CustomerRepository;
import com.bankapp.bankapp.dtos.request.InquireBvnRequest;
import com.bankapp.bankapp.dtos.response.InquireBvnResponse;
import com.bankapp.bankapp.exception.ValidateBvnException;
import com.bankapp.bankapp.service.interfaceClass.NibbsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NibbsServiceImpl implements NibbsService {
    @Autowired
    CustomerRepository  customerRepository;

    @Autowired
    CbnRepository  cbnRepository;
    @Override
    public InquireBvnResponse createBvn(InquireBvnRequest inquireBvnRequest) {
        validatePhoneNumber(inquireBvnRequest);
        validateBvnUser(inquireBvnRequest);
        return generateNewBvn(inquireBvnRequest);
    }

    public InquireBvnResponse fetchBvn(InquireBvnRequest inquireBvnRequest) {
       validateBvn(inquireBvnRequest);
       return returnBvn(inquireBvnRequest);
    }

    @Override
    public void clear() {
        Cbn cbn = cbnRepository.findFirstBy();
        Nibss nibss = cbn.getNibss();
        nibss.getBvns().clear();
        cbn.setNibss(nibss);
        cbnRepository.save(cbn);
    }


    private InquireBvnResponse generateNewBvn( InquireBvnRequest inquireBvnRequest) {
        String bvn = generateBvn();
        Cbn cbn = cbnRepository.findFirstBy();
        Nibss nibss = cbn.getNibss();
        nibss.getBvns().put(inquireBvnRequest.getPhoneNumber(), bvn);
        cbn.setNibss(nibss);
        cbnRepository.save(cbn);
        Customer customer= customerRepository.findByPhoneNumber(inquireBvnRequest.getPhoneNumber());
        customer.setBvn(bvn);
        customerRepository.save(customer);
        InquireBvnResponse response = new InquireBvnResponse();
        response.setBvn(nibss.getBvns().get(inquireBvnRequest.getPhoneNumber()));
        response.setMessage("Success");
        return response;
    }
    private String generateBvn() {
        Cbn cbn = cbnRepository.findFirstBy();
        Nibss nibss = cbn.getNibss();
        nibss.setCount(nibss.getCount() + 1);
        cbn.setNibss(nibss);
        cbnRepository.save(cbn);
        return String.format("%07d", nibss.getCount());
    }

    private void validateBvnUser(InquireBvnRequest inquireBvnRequest) {
        if(cbnRepository.findFirstBy().getNibss().getBvns().containsKey(inquireBvnRequest.getPhoneNumber())) {
            throw  new ValidateBvnException("USER ALREADY EXISTS");
        }
    }
    private void validateBvn (InquireBvnRequest inquireBvnRequest) {
        if(!cbnRepository.findFirstBy().getNibss().getBvns().containsKey(inquireBvnRequest.getPhoneNumber())){
            throw  new ValidateBvnException("CREATE BVN PROFILE WITH A BANK");
        };
    }

    private InquireBvnResponse returnBvn(InquireBvnRequest inquireBvnRequest) {
        InquireBvnResponse response = new InquireBvnResponse();
        response.setBvn(cbnRepository.findFirstBy().getNibss().getBvns().get(inquireBvnRequest.getPhoneNumber()));
        response.setMessage("BVN RETRIEVED SUCCESSFULLY");
        return response;
    }
    private void validatePhoneNumber(InquireBvnRequest inquireBvnRequest) {
       Boolean exist = customerRepository.existsUserByPhoneNumber(inquireBvnRequest.getPhoneNumber());
        if(exist==null||!exist) {
            throw new ValidateBvnException("PHONE NUMBER DOES NOT EXIST");
        }
    }

}
