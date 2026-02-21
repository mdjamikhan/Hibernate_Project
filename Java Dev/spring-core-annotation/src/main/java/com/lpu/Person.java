package com.lpu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	
	@Value("101")
	private int id;
	
	@Value("MD Jami Khan")
	private String name;
	
	@Autowired  //DI for Object  It is create a object and inject // It is only use for object reference
	private AdharCard card;
	
	@Autowired
	
	public Person(AdharCard card) {
		this.card=card;
	}
	
	
	
	
	
	
	
	@Autowired //Setter DI  
	public void setCard(AdharCard card) {
		this.card = card;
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
	public void setName(String name) {
		this.name = name;
	}
	public AdharCard getCard() {
		return card;
	}
	
	
	
	
	
	

}
