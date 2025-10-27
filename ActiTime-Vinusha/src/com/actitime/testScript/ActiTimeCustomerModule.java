package com.actitime.testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.generic.FileLib;
import com.selenium.pom.HomePage;
import com.selenium.pom.LoginPage;
import com.selenium.pom.TaskListPage;

@Listeners(com.actitime.generic.ListenerImplementation.class)
public class ActiTimeCustomerModule extends BaseClass
{   FileLib f=new FileLib();
	@Test
	public void createCustomer() throws EncryptedDocumentException, IOException, InterruptedException
	{ 
		 String unName=f.readExcelData("createCustomer", 5, 1);
		  String desc=f.readExcelData("createCustomer", 5, 2);
		 	
		  HomePage h=new HomePage(driver);
		  h.getTaskLink().click();
		  //driver.findElement(By.linkText("TASKS")).click();
		  Thread.sleep(5000
				  );
		  TaskListPage t=new TaskListPage(driver);
		  t.getAddNewBtn().click();
		//driver.findElement(By.xpath("//div[text()='Add New']")).click();
		
		t.getAddNewCustomer().click();Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[text()='+ New Customer']")).click();
		
		t.getCustName().sendKeys(unName);Thread.sleep(2000);
		//driver.findElement(By.id("customerLightBox_nameField")).sendKeys("Vinusha");
		
		t.getCustDesc().sendKeys(desc);Thread.sleep(2000);
		//driver.findElement(By.id("customerLightBox_descriptionField")).sendKeys("Hi Selenium with POm");
		
		t.getCreateCust().click();Thread.sleep(2000);
		//driver.findElement(By.xpath("//span[contains(text(),'Create Customer')]")).click();
		
		String actualText=t.getConfirmationMsg().getText();
		
		//Assert.assertEquals(actualText, "Customer'"+unName+"'has been craeted");
	}
	
	@Test
	public void deleteCustomer() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage h=new HomePage(driver);
		h.getTaskLink();
		
		TaskListPage t=new TaskListPage(driver);
		String userName=f.readExcelData("createCustomer", 1, 1);
		
		t.getSerachBox().sendKeys(userName);
		t.getSettingsBtn().click();
		t.getActionsBtn().click();
		t.getDeleteBtn().click();
		t.getDeletePermanently().click();
		String text=t.getConfirmationMsg().getText();
		System.out.println(text);
		//Assert.assertEquals(actualText, "Customer'"+unName+"'has been deleted");
	}
	

}
