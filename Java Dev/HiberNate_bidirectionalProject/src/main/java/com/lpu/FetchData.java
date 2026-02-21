package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class FetchData {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Person p=em.find(Person.class, 10);
		
		Adhar info=p.getAdhar();
		
		System.out.println("ID: "+p.getId()+" Name: "+p.getName()+" Location: "+info.getLocation());
		
		
	}

}
