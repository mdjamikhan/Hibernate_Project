package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateStudent {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		//For Update we have to use EntityTransaction
		Student23 s1=em.find(Student23.class, 1);  //First we have to find the student
		s1.setName("MD Zahir Khan");
		tr.begin();
		em.merge(s1);  //It   use to Update the Data of Student 
		tr.commit();
		
		System.out.println("Updated");
		
		   
	}

}
