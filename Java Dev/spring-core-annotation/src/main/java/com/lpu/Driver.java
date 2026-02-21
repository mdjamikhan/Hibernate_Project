package com.lpu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		
		ApplicationContext context=new AnnotationConfigApplicationContext(Myconfig.class); // here we pass class name like we pass config.xml
		
		   // getBeans is use to create a object of only components class
		
		
 
//		
//		Student s=context.getBean("myStudent",Student.class);
//		s.study();
//		System.out.println(s.getId());
//		System.out.println(s.getName());
//		s.getName();
		
 
		
		
		Person p=context.getBean("person",Person.class);
		
		System.out.println(p.getId());
		System.out.println(p.getName());
		
		AdharCard adharCard=p.getCard();
		adharCard.getInfo();
	 
		
		
 		
	}

}
