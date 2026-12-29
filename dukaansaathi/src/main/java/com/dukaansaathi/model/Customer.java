package com.dukaansaathi.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="customers")
public class Customer {
 @Id private String id; private String ownerId; private String name; private String phone;
 public Customer(){} public Customer(String name,String phone){this.name=name;this.phone=phone;}
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getOwnerId(){return ownerId;} public void setOwnerId(String v){ownerId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}
