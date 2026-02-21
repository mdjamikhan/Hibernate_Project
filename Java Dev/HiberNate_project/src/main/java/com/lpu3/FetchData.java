package com.lpu3;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchData {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Person p=em.find(Person.class, 11);
		System.out.println(p.getId());
		System.out.println(p.getName());
		
		Adhar a=p.getAdhar();
		
		System.out.println(a.getLocation());
		
		
	}

}
