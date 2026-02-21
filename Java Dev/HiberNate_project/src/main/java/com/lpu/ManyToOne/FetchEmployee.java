package com.lpu.ManyToOne;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class FetchEmployee {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Query query=em.createQuery("select s from CompanyEmployee s");
		
		List<CompanyEmployee> ls=query.getResultList();
		
		for(CompanyEmployee c:ls) {
			Company cdata=c.getCompany();			
			System.out.println("ID: "+c.getId()+" Name:"+c.getName()+" Comapny: "+c.getCompany()+" Salary: "+c.getSal());
			
			System.out.println("Company Data: "+cdata.getId()+" Company Name: "+cdata.getName()+" Company Location: "+cdata.getLoc());
			System.out.println("***************************************");
		}
			
		 
		
		
	}

}
