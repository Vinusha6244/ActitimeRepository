package com.actitime.testScript;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.generic.FileLib;
import com.selenium.pom.HomePage;
import com.selenium.pom.UserPage;
@Listeners(com.actitime.generic.ListenerImplementation.class)
public class UserModule extends BaseClass {
	FileLib f=new FileLib();
	@Test
	public void createUser() throws EncryptedDocumentException, IOException, InterruptedException
	{
		String fName=f.readExcelData("adduser", 1, 1);
		String lName=f.readExcelData("adduser", 1, 2);
		String email=f.readExcelData("adduser", 1, 3);
		String userName=f.readExcelData("adduser", 1, 4);
		String pwd=f.readExcelData("adduser", 1, 5);
		String pwdCopy=f.readExcelData("adduser", 1, 6);
		
		HomePage h=new HomePage(driver);
		h.getUsersLink().click();
	    //driver.findElement(By.linkText("USERS")).click();
		UserPage us=new UserPage(driver);
		us.getAddUserLink().click();
	    //driver.findElement(By.xpath("//div[text()='Add User']")).click();
	    us.getFirstNmTbx().sendKeys(fName);
		//driver.findElement(By.id("userDataLightBox_firstNameField")).sendKeys("Vinusha");
	    us.getLastNmTbx().sendKeys(lName);
	    //driver.findElement(By.id("userDataLightBox_lastNameField")).sendKeys("G");
	    us.getEmailTbx().sendKeys(email);
	    //driver.findElement(By.id("userDataLightBox_emailField")).sendKeys("vinu@gmail.com");
	    us.getUserNmTbx().sendKeys(userName);
	    //driver.findElement(By.id("userDataLightBox_usernameField")).sendKeys("Vinu");
	    us.getPwdTbx().sendKeys(pwd);
	    //driver.findElement(By.name("password")).sendKeys("vinu123");
	    us.getPwdCopyTbx().sendKeys(pwdCopy);
	    //driver.findElement(By.name("passwordCopy")).sendKeys("vinu123");
	    us.getCreateUserLink().click();
	    //driver.findElement(By.xpath("//span[text()='Create User']")).click();
	
	}
}
