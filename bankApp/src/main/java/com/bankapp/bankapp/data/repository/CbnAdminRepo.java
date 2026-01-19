package com.bankapp.bankapp.data.repository;

import com.bankapp.bankapp.data.models.CbnAdmin;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CbnAdminRepo extends MongoRepository<CbnAdmin, String> {
}
