package com.lp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Ddriver {
	
	public static void main(String[] args) {
		
		ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		
		Employee e=context.getBean("Emp",Employee.class);
		
		
		e.start();
		
	}

}
