package com.bankapp.bankapp.data.repository;

import com.bankapp.bankapp.data.models.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends MongoRepository<Customer,String> {
   Boolean existsUserByPhoneNumber(String phoneNumber);

    Customer findCustomerByBvn(String bvn);

    Customer findByPhoneNumber(String phoneNumber);
}
