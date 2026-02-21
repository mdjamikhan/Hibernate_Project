package com.lpu;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class findStudentBYID {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Student23 s1=em.find(Student23.class,1);
		System.out.println("Student ID: "+s1.getStudentID()+"Name: "+s1.getName()+"PhoneNo: "+s1.getPhone()+"Marks: "+s1.getMarks());
		
	
		
		
	}

}
