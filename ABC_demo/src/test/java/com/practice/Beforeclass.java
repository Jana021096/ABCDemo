package com.practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Beforeclass {
	/* 
	 * open application
	 * login the application
	 * logout the application
	 */
		
		@Test (priority=1)
		void search() {
			System.out.println("searched successfully successfully");
		}
		@Test (priority=2)
		void advsearch() {
			System.out.println("searched successfully successfully");
		}
		@BeforeClass
		void login() {
			System.out.println("loggedin successfully");

		}
@AfterClass
		void logout() {
			System.out.println("loggedout successfully");
	}
	

}
