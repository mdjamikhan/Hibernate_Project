package com.lpu.Ecommer;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class OrderCom {

    @Id
    private int orderID;
    private String orderDate;

    @ManyToOne
    private Customer customer;

    @ManyToMany
 
    private List<Product> products;

 
    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
