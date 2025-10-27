package com.actitime.generic;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.selenium.pom.HomePage;
import com.selenium.pom.LoginPage;

public class BaseClass {
	public static WebDriver driver;
	FileLib f=new FileLib();
	
	@BeforeTest
	public void openBroweser() throws IOException 
	{   String url=f.readPropertyData("url");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get(url);
		//driver.get("http://localhost/login.do");
		Reporter.log("openBrowser", true);
	}
	
	@BeforeMethod
	public void login() throws EncryptedDocumentException, IOException 
	{ 
		LoginPage l=new LoginPage(driver);
		String unName=f.readPropertyData("username");
		//l.getUnTbx().sendKeys(unName);
	    driver.findElement(By.id("username")).sendKeys("admin");
		String pwd=f.readPropertyData("password");
		l.getPwdTbx().sendKeys(pwd);
	    //driver.findElement(By.name("pwd")).sendKeys("manager");
		l.getLoginBtn().click();
	    //driver.findElement(By.xpath("//div[text()='Login ']")).click();
		Reporter.log("login", true);	
	}
	
	@AfterMethod
	public void logout() throws InterruptedException 
	{  
		HomePage h=new HomePage(driver);
	    //h.getLogOutLink().click();
		driver.findElement(By.id("logoutLink")).click();
		Reporter.log("logout", true);
	}
	
	@AfterTest
	public void closeBroweser() 
	{
		driver.quit();
		Reporter.log("closeBrowser", true);
	}

}
