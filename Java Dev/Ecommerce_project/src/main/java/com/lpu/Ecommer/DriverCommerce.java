package com.lpu.Ecommer;

import jakarta.persistence.*;
import java.util.*;

public class DriverCommerce {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tr = em.getTransaction();

        // Create Category
        Categories cat = new Categories();
        cat.setCat_id(1);
        cat.setCateg_name("Electronics");
        cat.setCateg_type("Gadgets");

        // Create Customer
        Customer cust = new Customer();
        cust.setId(101);
        cust.setName("Jami");
        cust.setEmail("jami@gmail.com");
        cust.setAddress("Delhi");

        // Create Products
        Product p1 = new Product();
        p1.setProd_id(1001);
        p1.setProduct_Name("Laptop");
        p1.setCategories(cat);

        Product p2 = new Product();
        p2.setProd_id(1002);
        p2.setProduct_Name("Mobile");
        p2.setCategories(cat);

        // Create Order
        OrderCom order = new OrderCom();
        order.setOrderID(5001);
        order.setOrderDate("2026-02-12");
        order.setCustomer(cust);

        List<Product> productList = new ArrayList<>();
        productList.add(p1);
        productList.add(p2);

        order.setProducts(productList);

        tr.begin();

        em.persist(cat);
        em.persist(cust);
        em.persist(p1);
        em.persist(p2);
        em.persist(order);

        tr.commit();

        em.close();
        emf.close();

        System.out.println(" Data inserted successfully!");
    }
}
