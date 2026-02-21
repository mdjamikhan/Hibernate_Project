package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Person p1=new Person();
		p1.setId(10);
		p1.setName("Jami");
 		
		Adhar ad=new Adhar();
		ad.setId(101);
		ad.setLocation("Bihar");
		
		
		p1.setAdhar(ad);  //give adhar to person
		ad.setPerson(p1);  // give person to adhar
		
		tr.begin();
		em.persist(p1);
		
		em.persist(ad);
		
		tr.commit();
	}

}
