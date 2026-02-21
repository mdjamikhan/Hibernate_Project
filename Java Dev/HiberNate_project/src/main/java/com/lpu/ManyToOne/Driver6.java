package com.lpu.ManyToOne;

import jakarta.persistence.*;

public class Driver6 {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		Company com=new Company();
		com.setId(102);
		com.setName("TCS");
		com.setLoc("Pune");
		
		CompanyEmployee ce=new CompanyEmployee();
		ce.setCompany(com);
		ce.setId(3);
		ce.setName("Zahir");
		ce.setSal(8000000);
		ce.setCompany(com);
		CompanyEmployee ce2=new CompanyEmployee();
		
		ce2.setCompany(com);
		ce2.setId(4);
		ce2.setName("Golu");
		ce2.setSal(9000000);
		
		tr.begin();
		em.persist(ce);
		em.persist(ce2);
		em.persist(com);
		tr.commit();
		
		
		
	}

}
