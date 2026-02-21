package com.lpu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	
	public static void main(String[] args) {
		
		ApplicationContext context= new AnnotationConfigApplicationContext(Myconfig.class); //It is J2EE Container
		Employee e=context.getBean("Employ",Employee.class);
		
		
		
		System.out.println(e.getId());
		
		System.out.println(e.getName());
		System.out.println(e.getSal());
		
		
	}

}
