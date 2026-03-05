package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstClass {

/* 
 * open application
 * login the application
 * logout the application
 */
	
	@Test (priority=1)
	void openApp() {
		System.out.println("opened successfully");
	}
  
	@Test (priority = 2)
	void login() {
		System.out.println("loggedin successfully");

	}

	@Test (priority = 3)
	void logout() {
		System.out.println("loggedout successfully");
}
}

