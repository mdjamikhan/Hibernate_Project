package com.lpu.OneToMany;

import java.util.Arrays;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class newDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Account ac=new Account();
		ac.setId(10);
		ac.setName("Jami");
		ac.setBalance(500);
		Account ac2=new Account();
		ac2.setId(11);
		ac2.setName("Adil");
		ac2.setBalance(1000);
		Account ac3=new Account();
		ac3.setId(12);
		ac3.setName("Zahir");
		ac3.setBalance(2000);
		
		Bank b =new Bank();
		b.setName("SBI");
		b.setId(101);
		b.setLocation("Bihar");
		
		
		Bank b2 =new Bank();
		
		b2.setName("CBI");
		b2.setId(102);
		b2.setLocation("patna");
		
		b.setAccounts(Arrays.asList(ac,ac2));
		b2.setAccounts(Arrays.asList(ac3));
		
		ac.setBank(b);
		ac2.setBank(b);
		
		ac3.setBank(b2);
		
		tr.begin();
		em.persist(b);
		em.persist(b2);
		em.persist(ac);
		em.persist(ac2);
		em.persist(ac3);
		
		tr.commit();
	}
}
		