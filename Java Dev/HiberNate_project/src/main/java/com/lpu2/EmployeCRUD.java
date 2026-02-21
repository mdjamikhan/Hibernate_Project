package com.lpu2;

public interface EmployeCRUD {
	void saveEmployee(EmployeeDetails e);
	
	void updateEmployeeName(int id,String name);
	void updateEmployeePhone(int id,String phone);
	void deleteEmployee(int id);
	void findEmployee(int id);
	

}
