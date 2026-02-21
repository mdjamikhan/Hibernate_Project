package com.lpu.Ecommer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Categories {
	@Id
	private int cat_id;
	private String Categ_name;
	private String categ_type;
	
	
	public int getCat_id() {
		return cat_id;
	}
	public void setCat_id(int cat_id) {
		this.cat_id = cat_id;
	}
	public String getCateg_name() {
		return Categ_name;
	}
	public void setCateg_name(String categ_name) {
		Categ_name = categ_name;
	}
	public String getCateg_type() {
		return categ_type;
	}
	public void setCateg_type(String categ_type) {
		this.categ_type = categ_type;
	}
	
	
	
	

}
