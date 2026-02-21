package com.lpu;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student23")
public class Student23 implements Serializable {

    @Id
    private int studentID;
    private String name;
    private long phone;
    private double marks;
    public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}

    public int getStudentID() {
        return studentID;
    }
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public long getPhone() {
        return phone;
    }
    public void setPhone(long phone) {
        this.phone = phone;
    }
    public String toString() {
    	
    	return "StudentID"+ studentID+" Name: "+name+" Phone: "+phone+" Marks: " +marks;
    }
}
