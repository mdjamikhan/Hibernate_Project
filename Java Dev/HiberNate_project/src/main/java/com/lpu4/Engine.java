package com.lpu4;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Engine {
	@Id
	private int id;
	private String CC;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCC() {
		return CC;
	}
	public void setCC(String cC) {
		CC = cC;
	}
	
	
	

}
