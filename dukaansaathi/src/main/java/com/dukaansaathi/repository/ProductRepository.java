package com.dukaansaathi.repository;
import java.util.*; import org.springframework.data.mongodb.repository.MongoRepository; import com.dukaansaathi.model.Product;
public interface ProductRepository extends MongoRepository<Product,String> { List<Product> findByOwnerId(String ownerId); Optional<Product> findByIdAndOwnerId(String id,String ownerId); Optional<Product> findByBarcodeAndOwnerId(String barcode,String ownerId); boolean existsByBarcodeAndOwnerId(String barcode,String ownerId); }
