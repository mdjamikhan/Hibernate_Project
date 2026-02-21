package com.lpu4;

import java.util.List;

import com.lpu3.Adhar;
import com.lpu3.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Driver4 {
	
	private static EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	private static EntityManager em=emf.createEntityManager();
	
	private static EntityTransaction tr=em.getTransaction();
	
	public static void addData() {
		Engine e=new Engine();
		e.setId(13);
		e.setCC("1350CC");
		
		Car c=new Car();
		c.setID(4);
		c.setBrand("Nexon");
		c.setEngine(e);
		
		tr.begin();
		em.persist(e);
		em.persist(c);
		tr.commit();
		
	}
	public static void updateCar(int id,String brand) {
		
		Car cc=em.find(Car.class, id);
		Engine ee=cc.getEngine();
		
		tr.begin();
		cc.setBrand("Mahindra");
		ee.setCC("550CC");
		
		
		em.merge(cc);
		em.merge(ee);
		
		tr.commit();
	
		
		
		
	}
	
	public static void DeleteCar(int id) {
		
		Car cc=em.find(Car.class, id);
		Engine ee=cc.getEngine();
		tr.begin();
		em.remove(ee);
		em.remove(cc);
		tr.commit();
		
		
	}
	public static void FetchData(int id) {
		Car p=em.find(Car.class, 1);
		System.out.println(p.getBrand());
		System.out.println(p.getID());
		
		Engine a=p.getEngine();
		
		System.out.println(a.getCC());
		
		
	}
	
	public static void FetchByBrand(int id) {
		 
		
	    Query query = em.createQuery("select s from Car s where s.brand = :b");
		query.setParameter("b", "Nexon");
		List<Car> ls=query.getResultList();
		for(Car it: ls) {
			System.out.println(it.getID()+" "+it.getBrand());
		}

				
		
		
		
		
		
 
		
		
	}
	
	public static void main(String[] args) {
		//addData();
		//DeleteCar(1);
		FetchData(1);
		FetchByBrand(1);
		

		
		
		
		
		
	}

}
