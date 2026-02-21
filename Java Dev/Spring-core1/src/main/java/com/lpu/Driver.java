package com.lpu;

 import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.lp.Laptop;

public class Driver {
	public static void main(String[] args) {
		
		//BeanFactory b;
		
		//Creating the container
		ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");
		 
		
		//System.out.println("Main Start");
		//Student student=new Student();
		
		Student s=context.getBean("myStudent",Student.class); //IOC
		
		Employee e=context.getBean("emp",Employee.class); //IOC
		
		
		System.out.println(e.getId());
		System.out.println(e.getName());
		Laptop l=e.getLaptop();
		
// 		s.study();
//		e.work();
//		
		l.start();
		//System.out.println("Main End");
		
	}

}
