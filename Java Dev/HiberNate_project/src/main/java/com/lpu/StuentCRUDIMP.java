package com.lpu;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class StuentCRUDIMP implements StudentCRUD {
	private static  EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	private static  EntityManager em=emf.createEntityManager();
	private static EntityTransaction tr=em.getTransaction();
	private static Query query=em.createQuery("select s from Student23 s");
	
	private static Student23 s1=null;
	
	
	public void saveStudent(Student23 s) {
		
		tr.begin();
		
		s.setName("Zoya");
		s.setStudentID(1);
		s.setPhone(99878);
		s.setMarks(78);
		em.persist(s);
		
		tr.commit();
		System.out.println("Data is Save");
		
	}
	
	public void updateStudentName(int id,String name) {
		
		s1=em.find(Student23.class, id); 
		s1.setName(name);
		tr.begin();
		em.merge(s1);  //It   use to Update the Data of Student 
		tr.commit();

		
		System.out.println("Updated");
		
	}
	public void updateStudentPhone(int id,long phone) {
		s1=em.find(Student23.class, id);
		tr.begin();
		s1.setPhone(phone);
		em.merge(s1);
		tr.commit();
	}
	public void deleteStudent(int id) {
		s1=em.find(Student23.class, id);
		tr.begin();
		 
		em.remove(s1);
		tr.commit();
	}
	
	public void displayDetails( ) {
		List<Student23> ls=query.getResultList();
		
		for(Student23 it:ls) {
			System.out.println("Student ID: "+it.getStudentID()+"Name: "+it.getName()+"PhoneNo: "+it.getPhone()+"Marks: "+it.getMarks());

			
		}
		
		
	}
	public void findStudent(int id) {
		  s1=em.find(Student23.class, id);
		System.out.println("Student ID: "+s1.getStudentID()+"Name: "+s1.getName()+"PhoneNo: "+s1.getPhone()+"Marks: "+s1.getMarks());

	}
	public static void main(String[] args) {
		StuentCRUDIMP s=new StuentCRUDIMP();
		//Student23 s1=new Student23();
		s1=new Student23();
		//s.updateStudentName(2, "jami khan");
		//s.saveStudent(s1);
		//s.updateStudentPhone(3, 12344);
		//s.deleteStudent(3);
		//s.findStudent(5);
		
		
		s.displayDetails();
		
		
		
		
	}
	

}
