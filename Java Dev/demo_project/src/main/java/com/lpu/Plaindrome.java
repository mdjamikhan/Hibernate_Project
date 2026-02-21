package com.lpu;

public class Plaindrome {
	public boolean checkPali(String aa) {
        String check=aa.chars().mapToObj(a->(char)Character.toLowerCase(a)).collect(StringBuilder::new,StringBuilder::append,StringBuilder::append).reverse().toString();
        
        return aa.toLowerCase().equals(check); 

	}

}
