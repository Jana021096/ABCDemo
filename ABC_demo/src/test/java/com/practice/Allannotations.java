package com.practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Allannotations {
	@BeforeSuite
	void bs() {
		System.out.println("This  is before suite");
	}
	
	@AfterSuite
	void as() {
		System.out.println("This  is after suite");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("This  is before test");
	}

	@AfterTest
	void at() {
		System.out.println("This  is after test");
	}
	
	@BeforeClass
	void bclass() {
		System.out.println("This  is before class");
	}
	
	@AfterClass
	void aclass() {
		System.out.println("This  is after class");
	}
	
	@BeforeMethod
	void bm() {
		System.out.println("This  is before method");
	}
	@AfterMethod
	void am() {
		System.out.println("This  is After method");
	}
	@Test
	void tm1() {
		System.out.println("This  is test method1");
	}
	@Test
	void tm2() {
		System.out.println("This  is test method2");
	}

}
