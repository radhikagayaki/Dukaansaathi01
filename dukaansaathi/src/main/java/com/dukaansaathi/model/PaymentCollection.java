package com.dukaansaathi.model;
import java.time.LocalDateTime;
public class PaymentCollection { private double amount; private String method; private LocalDateTime collectedAt;
 public PaymentCollection(){} public PaymentCollection(double amount,String method,LocalDateTime collectedAt){this.amount=amount;this.method=method;this.collectedAt=collectedAt;}
 public double getAmount(){return amount;} public void setAmount(double v){amount=v;} public String getMethod(){return method;} public void setMethod(String v){method=v;} public LocalDateTime getCollectedAt(){return collectedAt;} public void setCollectedAt(LocalDateTime v){collectedAt=v;}
}
