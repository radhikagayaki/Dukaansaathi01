package com.dukaansaathi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {
    @Id private String id;
    private String ownerName;
    private String shopName;
    private String email;
    private String mobile;
    private String password;

    public String getId(){return id;} public void setId(String v){id=v;}
    public String getOwnerName(){return ownerName;} public void setOwnerName(String v){ownerName=v;}
    public String getShopName(){return shopName;} public void setShopName(String v){shopName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getMobile(){return mobile;} public void setMobile(String v){mobile=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
}
