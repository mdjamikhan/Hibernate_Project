package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
public class DeleteStudent {
	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		Student23 s1=em.find(Student23.class, 1);
		
		tr.begin();
		em.remove(s1);
		tr.commit();
		
		System.out.println("Delete Successfully");
		
		
 
 
	}

}
