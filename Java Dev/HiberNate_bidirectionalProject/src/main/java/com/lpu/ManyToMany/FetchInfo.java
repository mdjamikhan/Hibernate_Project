package com.lpu.ManyToMany;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchInfo {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Student student= em.find(Student.class, 10);
		
 
		
//		
//		Query query = em.createQuery("update Subject s set s.trainer = :newName where s.trainer = :oldName");
//		
//		query.setParameter("newName", "Sandeep");
//		query.setParameter("oldName", "Ravi");
//		
//		
//		
//		query.executeUpdate();
	
		
		
 
		
		
		
		
		
	}

}
