package com.lpu;

import org.springframework.beans.factory.annotation.Value;
 import org.springframework.stereotype.Component;

@Component(value = "Employ")

public class Employee {
	// @Value("101")
	private int id;
	//@Value("jami")
	private String name;
	
	private double sal;
	
	
	
	
	
	
	
	public Employee( @Value("102") int id,  @Value("ADIL") String name,  @Value("900000") double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public double getSal() {
		return sal;
	}
	//@Value("5000000")
	public void setSal(double sal) {
		this.sal = sal;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	//@Value("Zahir")
	public void setName(String name) {
		this.name = name;
	}
	
	
	

}
