package com.lpu.test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.lpu.Plaindrome;
 

public class TestDemo {
	Plaindrome cal=new Plaindrome();
	
	@Test
	public void m1() {
		System.out.println("hello");;
	}
	@Test
	public void m2() {
		System.out.println("hello2");
	}
	@Test
	public void m3() {
		int a=10;
		int b=20;
		if(a+b==30) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
	@Test
	public void m4() {
		boolean check=cal.checkPali("Madam");
		Assertions.assertEquals(true,check);
	}
 
}
