package com.lpu.ManyToMany;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class updatedetailsById {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Student student= em.find(Student.class, 10);
		
		List<Subject> sub= student.getSubject();
	
		
		for(Subject s:sub) {
			String  change=s.getTrainer();
			
			if(change.equals("Sandeep")) {
				tr.begin();
				s.setTrainer("Ravi");
				em.merge(s);
				tr.commit();
				
			}
			
		}
	}
	

}
