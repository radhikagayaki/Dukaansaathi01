package com.dukaansaathi.model;
import java.time.LocalDateTime; import java.util.List; import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="bills")
public class Bill {
 @Id private String id; private String ownerId; private String customerName; private String customerPhone; private List<BillItem> items; private double total; private double cashAmount; private double phonePeAmount; private double creditAmount; private List<PaymentCollection> paymentCollections; private String paymentStatus; private LocalDateTime createdAt;
 public String getId(){return id;} public void setId(String v){id=v;} public String getOwnerId(){return ownerId;} public void setOwnerId(String v){ownerId=v;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String v){customerName=v;} public String getCustomerPhone(){return customerPhone;} public void setCustomerPhone(String v){customerPhone=v;}
 public List<BillItem> getItems(){return items;} public void setItems(List<BillItem> v){items=v;} public double getTotal(){return total;} public void setTotal(double v){total=v;}
 public double getCashAmount(){return cashAmount;} public void setCashAmount(double v){cashAmount=v;} public double getPhonePeAmount(){return phonePeAmount;} public void setPhonePeAmount(double v){phonePeAmount=v;}
 public double getCreditAmount(){return creditAmount;} public void setCreditAmount(double v){creditAmount=v;} public List<PaymentCollection> getPaymentCollections(){return paymentCollections;} public void setPaymentCollections(List<PaymentCollection> v){paymentCollections=v;}
 public String getPaymentStatus(){return paymentStatus;} public void setPaymentStatus(String v){paymentStatus=v;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
