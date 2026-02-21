package com.lpu5;

import jakarta.persistence.*;
import java.util.*;

public class fetchAccount {
	public static void main(String[] args) {
		
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction tr=em.getTransaction();
		
		Query query=em.createQuery("Select s from Bank s");
		List<Bank>b=query.getResultList();
		
		for(Bank it:b ) {		
			List<Account> ls=it.getAccountList();
			System.out.println(it.getId()+" Bank Name: "+it.getBankName()+" Location: "+it.getLocation());
			
			
			for(Account s:ls) {
				System.out.println("ID: "+s.getId()+" Name: "+s.getName()+" Salary: "+s.getSalary());
			}
			
		}
				
		
	}

}
