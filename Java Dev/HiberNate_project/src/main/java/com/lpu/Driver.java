package com.lpu;

import java.util.List;

import com.lpu3.Adhar;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction tr=em.getTransaction();
        
        Query query=em.createQuery("select s from Student23 s");
        
        List<Student23>ls=query.getResultList();
        
        
        Student23 s=new Student23();   //call the Entity Class
        
        /*
         * 
        // Set the data
        s.setStudentID(6);
        s.setName("Md Zahir Khan");
        s.setPhone(99583191);
        s.setMarks(99);
        
        tr.begin(); //It start the Transaction 
        
        em.persist(s); // It is basically use to save into DataBase;
        
        
        tr.commit();  // After set the data Commit it
        
        
        */
        
//        for(Student23 it:ls) {
//    		System.out.println("Student ID: "+it.getStudentID()+" Name: "+it.getName()+" PhoneNo: "+it.getPhone()+" Marks: "+it.getMarks());
//
//        	
//        }
//  
        
        
        Adhar a=new Adhar();
        
        
 
        
        System.out.println("Done ");
        
        
		
	}

}
