package com.lpu.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import com.lpu.*;

public class TestCalculator {
	
	//if i use before all use Static 
	static Calculator cal=null;
	//Calculator cal=new Calculator();
	@BeforeAll
	public static void CreateAll() {
		System.out.println("Before all it will executed");
		cal=new Calculator();
	}
	@Test
	public void test() {
		int res=cal.add(3, 5);
		int res2=cal.add(6, 5);
	
		Assertions.assertEquals(8, res);
		Assertions.assertEquals(11, res2);
	}
	@Test
	public void test2() {
 		int res=cal.multi(3, 5);
		int res2=cal.multi(6, 5);
	
		Assertions.assertEquals(15, res);
		Assertions.assertEquals(30, res2);
	}
	@Test
	public void test3() {
		int res=cal.div(3, 5);
		int res2=cal.div(6, 5);
		
		Assertions.assertEquals(0, res);
		Assertions.assertEquals(1, res2);
	}
	@AfterAll
	public static void afterAll() {
		System.out.println("close all DB connection");
	}
	

}
