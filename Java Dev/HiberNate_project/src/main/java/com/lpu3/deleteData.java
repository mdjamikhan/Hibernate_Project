package com.lpu3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class deleteData {
	public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction tr=em.getTransaction();
        
        Person p=em.find(Person.class, 1);
        Adhar a=p.getAdhar();
//         p.setAdhar(null); // if i want to delete adharDetails make it null
        
        tr.begin();
       em.remove(p);
        em.remove(a);
        tr.commit();
	}

}
