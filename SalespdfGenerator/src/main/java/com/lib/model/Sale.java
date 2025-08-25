package com.lib.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity
public class Sale {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private int quantity;
private double price;
@Version
private int version;
public Long getId() {
	return id;
}
public String getName() {
	return name;
}
public int getQuantity() {
	return quantity;
}
public double getPrice() {
	return price;
}
public void setId(Long id) {
	this.id = id;
}
public void setName(String name) {
	this.name = name;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public void setPrice(double price) {
	this.price = price;
}
public int getVersion() { return version; 
} 
public void setVersion(int version) 
{ 
	this.version = version; 
	}
@Override
public String toString() {
	return ("id"+id+" name "+ name + "price -" +price+ "quantity" +quantity);
}

}
