package com.bankapp.bankapp.data.repository;

import com.bankapp.bankapp.data.models.BankAdmin;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends MongoRepository<BankAdmin, String> {
}
