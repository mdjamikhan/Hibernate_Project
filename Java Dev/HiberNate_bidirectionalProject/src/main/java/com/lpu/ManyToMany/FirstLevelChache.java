package com.lpu.ManyToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class FirstLevelChache {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		em.find(Student.class, 10); //DB
		em.find(Student.class, 10); //Chache
		em.find(Student.class, 11); //DB
		
		
		//It will create new chache memory
		
		EntityManager em2=emf.createEntityManager();
		
		em2.find(Student.class, 11); //DB
		
		
		
	}

}