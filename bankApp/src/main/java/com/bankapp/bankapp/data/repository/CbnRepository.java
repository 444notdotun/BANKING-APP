package com.bankapp.bankapp.data.repository;

import com.bankapp.bankapp.data.models.Cbn;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CbnRepository extends MongoRepository<Cbn,String> {
    Cbn findFirstBy();
}
