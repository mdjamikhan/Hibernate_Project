package com.lpu5;

 import java.util.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver5 {
	public static void main(String[] args) {
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em= emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Bank b=new Bank();
		b.setId(2);
		b.setBankName("CBI");
		b.setLocation("Phagwara");
		
		Account ac=new Account();
		ac.setName("Adil");
		ac.setId(12);
		ac.setSalary(250.0);
		Account ac2=new Account();
		ac2.setName("Golu");
		ac2.setId(13);
		ac2.setSalary(2500.0);
		List<Account>ls=new ArrayList<>();
		ls.add(ac);
		ls.add(ac2);
		
		b.setAccountList(ls);
		
		tr.begin();
		em.persist(b);
		em.persist(ac);
		em.persist(ac2);
		tr.commit();
				
		
		
	}

}
