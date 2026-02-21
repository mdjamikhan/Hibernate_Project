package com.lpu;

public interface StudentCRUD {
	
	void saveStudent(Student23 s);
	
	void updateStudentName(int id ,String name);

	void updateStudentPhone(int id,long phone);
	
	void deleteStudent(int id);
	
	void findStudent(int id);
	
	void displayDetails( );

}
