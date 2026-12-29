package com.dukaansaathi.repository;
import java.util.*; import org.springframework.data.mongodb.repository.MongoRepository; import com.dukaansaathi.model.Customer;
public interface CustomerRepository extends MongoRepository<Customer,String> { List<Customer> findByOwnerId(String ownerId); Optional<Customer> findByIdAndOwnerId(String id,String ownerId); Optional<Customer> findByPhoneAndOwnerId(String phone,String ownerId); boolean existsByPhoneAndOwnerId(String phone,String ownerId); }
