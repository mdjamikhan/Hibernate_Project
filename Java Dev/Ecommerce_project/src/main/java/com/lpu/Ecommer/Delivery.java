package com.lpu.Ecommer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity

public class Delivery {
	
	@Id
	private int del_id;
	private String type;
	
	private String Status;

	public int getDel_id() {
		return del_id;
	}

	public void setDel_id(int del_id) {
		this.del_id = del_id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}
	
	
	
	
	

}
