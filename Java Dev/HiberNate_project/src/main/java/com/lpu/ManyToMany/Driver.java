package com.lpu.ManyToMany;

import java.util.Arrays;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		
		Subject s1=new Subject();
	
		s1.setId(101);
		s1.setName("java");
		s1.setTrainer("Ravi");
		
		Subject s2=new Subject();
		s2.setId(102);
		s2.setName("SQL");
		s2.setTrainer("Vaisnav");
		
		List<Subject> ls=Arrays.asList(s1,s2);
		
		StudentCourse sc1=new StudentCourse();
		sc1.setId(1);
		sc1.setName("jami");
		sc1.setPhone(9773);
		
		sc1.setSubjectList(ls);
		
		StudentCourse sc2=new StudentCourse();
		sc2.setId(2);
		sc2.setName("Zahir");
		sc2.setPhone(9958);
		sc2.setSubjectList(ls);
		
		
		tr.begin();
		em.persist(sc2);
		em.persist(sc1);
		
		em.persist(s1);
		em.persist(s2);
		tr.commit();
		
		
	}

}
