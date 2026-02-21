package com.lpu.Bookinfo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class bookDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
//		
//		Book b=new Book();
//		
//		b.setName("java");
//		b.setAuthor("Jami");
		
		
		Book b= em.find(Book.class, 1);
		b.setName("Java");
		tr.begin();
		em.merge(b);
		tr.commit();
		
	}

}
