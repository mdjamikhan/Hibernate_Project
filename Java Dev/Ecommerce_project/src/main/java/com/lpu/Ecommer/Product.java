package com.lpu.Ecommer;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Product {

    @Id
    private int prod_id;
    private String product_Name;

    @ManyToOne
    private Categories categories;

    @ManyToMany(mappedBy = "products")
    private List<OrderCom> orders;

    // getters & setters

    public int getProd_id() {
        return prod_id;
    }

    public void setProd_id(int prod_id) {
        this.prod_id = prod_id;
    }

    public String getProduct_Name() {
        return product_Name;
    }

    public void setProduct_Name(String product_Name) {
        this.product_Name = product_Name;
    }

    public Categories getCategories() {
        return categories;
    }

    public void setCategories(Categories categories) {
        this.categories = categories;
    }

    public List<OrderCom> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderCom> orders) {
        this.orders = orders;
    }
}
