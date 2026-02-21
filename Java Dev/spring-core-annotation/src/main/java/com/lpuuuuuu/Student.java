package com.lpuuuuuu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component

public class Student {
	
	@Value("MD ZAHIR KHAN")
	
	
	private String name;
	
	@Autowired
	
	private StudentID stuID;
	
	@Autowired
	
	public  Student(StudentID stuID) {
		this.stuID=stuID;
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public StudentID getStuID() {
		return stuID;
	}

	public void setStuID(StudentID stuID) {
		this.stuID = stuID;
	}
	
	
	

}
