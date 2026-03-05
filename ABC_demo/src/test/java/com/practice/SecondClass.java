package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondClass {
       WebDriver driver;
       
       
       void openApp() {
    	   driver = new ChromeDriver();
    	   driver.manage().window().maximize();
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
    	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       }
       
       void logo() throws InterruptedException {
    	   Thread.sleep(2000); 
    	   boolean logo = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
    	   System.out.println("logo displayed" + logo);
       }
       
       void login() throws InterruptedException {
    	 
    	   Thread.sleep(2000);
    	   driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
    	   Thread.sleep(2000);
    	   driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("admin123");
    	   Thread.sleep(2000);
    	   driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
       }
}
