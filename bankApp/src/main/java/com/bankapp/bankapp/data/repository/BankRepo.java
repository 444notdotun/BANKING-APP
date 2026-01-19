package com.bankapp.bankapp.data.repository;

import com.bankapp.bankapp.data.models.Bank;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepo extends MongoRepository<Bank, String> {
    Optional<Bank>findBankByBankName(String bankName);

}
