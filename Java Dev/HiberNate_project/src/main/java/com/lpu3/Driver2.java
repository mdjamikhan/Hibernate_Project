package com.lpu3;

 
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
 
public class Driver2 {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction tr=em.getTransaction();
                
        Adhar a=new Adhar();
  
        a.setId(20);
        a.setLocation("Narkatiaganj");
 

        Person p=new Person();
 
        p.setId(2);
        p.setName("jami");
        p.setAdhar(a);
 
        
        tr.begin();
        em.persist(p);
        em.persist(a);
        tr.commit();
        
        
        
 
        
        System.out.println("Done ");
        
        
		
	}

}
