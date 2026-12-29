package com.dukaansaathi.model;
import java.time.LocalDate; import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="stock_batches")
public class StockBatch { @Id private String id; private String ownerId; private String productId; private String productName; private double quantity; private LocalDate purchaseDate; private LocalDate expiryDate;
 public StockBatch(){} public String getId(){return id;} public void setId(String v){id=v;} public String getOwnerId(){return ownerId;} public void setOwnerId(String v){ownerId=v;}
 public String getProductId(){return productId;} public void setProductId(String v){productId=v;} public String getProductName(){return productName;} public void setProductName(String v){productName=v;}
 public double getQuantity(){return quantity;} public void setQuantity(double v){quantity=v;} public LocalDate getPurchaseDate(){return purchaseDate;} public void setPurchaseDate(LocalDate v){purchaseDate=v;} public LocalDate getExpiryDate(){return expiryDate;} public void setExpiryDate(LocalDate v){expiryDate=v;}
}
