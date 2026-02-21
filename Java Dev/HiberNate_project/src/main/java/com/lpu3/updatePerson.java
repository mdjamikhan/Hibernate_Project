package com.lpu3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class updatePerson {
	public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction tr=em.getTransaction();
        
        Person p=em.find(Person.class, 10);
        
        Adhar a=p.getAdhar();
        
        tr.begin();
        p.setName("md jami khan");
        a.setLocation("Narkatiaganj");
        em.merge(p);
   
        tr.commit();
        
        
	}

}
