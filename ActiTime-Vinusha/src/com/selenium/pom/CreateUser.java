package com.selenium.pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateUser {
	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("http://localhost/login.do");
	driver.findElement(By.id("username")).sendKeys("admin");
	driver.findElement(By.name("pwd")).sendKeys("manager");
	driver.findElement(By.xpath("//div[text()='Login ']")).click();
	driver.findElement(By.linkText("USERS")).click();
	driver.findElement(By.xpath("//div[text()='Add User']")).click();
	driver.findElement(By.id("userDataLightBox_firstNameField")).sendKeys("Vinusha");
	driver.findElement(By.id("userDataLightBox_lastNameField")).sendKeys("G");
	driver.findElement(By.id("userDataLightBox_emailField")).sendKeys("vinu@gmail.com");
	driver.findElement(By.id("userDataLightBox_usernameField")).sendKeys("Vinu");
	driver.findElement(By.name("password")).sendKeys("vinu123");
	driver.findElement(By.name("passwordCopy")).sendKeys("vinu123");
	driver.findElement(By.xpath("//span[text()='Create User']")).click();
	}

}
