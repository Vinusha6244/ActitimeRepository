package com.selenium.pom;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.actitime.generic.BaseClass;
import com.actitime.generic.FileLib;

public class CreateCustomer extends BaseClass {
	
	public static void main(String [] args) throws InterruptedException, IOException
	{
		
		 
		 Thread.sleep(2000);
		
		  WebDriver driver=new ChromeDriver(); 
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2)); 
		  driver.get("http://localhost/login.do");
		 
		  driver.findElement(By.id("username")).sendKeys("admin");
		  driver.findElement(By.name("pwd")).sendKeys("manager");
		  driver.findElement(By.xpath("//div[text()='Login ']")).click();
		 	
		//HomePage h=new HomePage(driver);
		//h.getTaskLink().click();
		driver.findElement(By.linkText("TASKS")).click();
		//TaskListPage t=new TaskListPage(driver);
		//t.getAddNewBtn().click();
		driver.findElement(By.xpath("//div[text()='Add New']")).click();
		//t.getAddNewCustomer().click();
		driver.findElement(By.xpath("//div[text()='+ New Customer']")).click();Thread.sleep(2000);
		//t.getCustName().sendKeys("Vinusha");
		driver.findElement(By.id("customerLightBox_nameField")).sendKeys("Anitha");Thread.sleep(2000);
		//t.getCustDesc().sendKeys("Hi Selenium with POM");
		driver.findElement(By.id("customerLightBox_descriptionField")).sendKeys("Hi Selenium with POm");Thread.sleep(2000);
		//t.getCreateCust().click();
		driver.findElement(By.xpath("//span[contains(text(),'Create Customer')]")).click();
		String text=driver.findElement(By.className("innerHtml")).getText();
		System.out.println(text);
		driver.quit();
	}

}
