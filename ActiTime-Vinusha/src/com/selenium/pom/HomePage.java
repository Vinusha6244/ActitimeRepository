package com.selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(linkText="TASKS")
	private WebElement taskLink;
	
	@FindBy(id="logOutLink")
	private WebElement logOutLink;
	
	@FindBy(linkText="USERS")
	private WebElement usersLink;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getTaskLink() {
		return taskLink;
	}

	public WebElement getLogOutLink() {
		return logOutLink;
	}

	public WebElement getUsersLink() {
		return usersLink;
	}

	
	
	
}
