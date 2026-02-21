package com.lpu.ManyToMany;

import java.util.Arrays;
 
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ManyDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		
		Student s=new Student();
		s.setId(12);
		s.setName("Golu");
		s.setPhone("9773649449");
		Student s2=new Student();
		s2.setId(13);
		s2.setName("Zoya");
		s2.setPhone("9958319161");
		
		
		Subject sub=new Subject();
		sub.setId(103);
		sub.setName("java");
		sub.setTrainer("Ravi");
		
		
		Subject sub2=new Subject();
		sub2.setId(104);
		sub2.setName("SQL");
		sub2.setTrainer("Vaisnav");
		
		
		
		s.setSubject(Arrays.asList(sub,sub2)); //give subject to student
		s2.setSubject(Arrays.asList(sub,sub2)); // give subject to student
		
		sub.setStudents(Arrays.asList(s,s2));  //give student to subject
		sub2.setStudents(Arrays.asList(s,s2)); // give student to subject
		
		tr.begin();
//		em.persist(sub2);
//		em.persist(sub);
		
		em.persist(s);
		em.persist(s2);
		
		
		tr.commit();
		
		
		
	}

}
