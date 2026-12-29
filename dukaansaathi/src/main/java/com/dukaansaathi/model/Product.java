package com.dukaansaathi.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="products")
public class Product {
 @Id private String id; private String ownerId; private String name; private String category; private String unit; private double price; private double quantity; private double lowStockLevel; private String barcode;
 public Product(){} public Product(String name,String category,String unit,double price,double quantity,double lowStockLevel){this.name=name;this.category=category;this.unit=unit;this.price=price;this.quantity=quantity;this.lowStockLevel=lowStockLevel;}
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getOwnerId(){return ownerId;} public void setOwnerId(String v){ownerId=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getUnit(){return unit;} public void setUnit(String v){unit=v;}
 public double getPrice(){return price;} public void setPrice(double v){price=v;}
 public double getQuantity(){return quantity;} public void setQuantity(double v){quantity=v;}
 public double getLowStockLevel(){return lowStockLevel;} public void setLowStockLevel(double v){lowStockLevel=v;}
 public String getBarcode(){return barcode;} public void setBarcode(String v){barcode=v;}
}
