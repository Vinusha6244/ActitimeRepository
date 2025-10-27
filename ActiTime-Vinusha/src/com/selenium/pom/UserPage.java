package com.selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserPage {
	
	@FindBy(xpath="//div[text()='Add User']")
	private WebElement  addUserLink;
	
	@FindBy(id="userDataLightBox_firstNameField")
	private WebElement  firstNmTbx;
	
	@FindBy(id="userDataLightBox_lastNameField")
	private WebElement  lastNmTbx;
	
	@FindBy(id="userDataLightBox_emailField")
	private WebElement  emailTbx;
	
	@FindBy(id="userDataLightBox_usernameField")
	private WebElement  userNmTbx;

	@FindBy(name="password")
	private WebElement  pwdTbx;
	
	@FindBy(name="passwordCopy")
	private WebElement  pwdCopyTbx;
	
	@FindBy(xpath="//span[text()='Create User']")
	private WebElement  createUserLink;
	
	public UserPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getAddUserLink() {
		return addUserLink;
	}

	public WebElement getFirstNmTbx() {
		return firstNmTbx;
	}

	public WebElement getLastNmTbx() {
		return lastNmTbx;
	}

	public WebElement getEmailTbx() {
		return emailTbx;
	}

	public WebElement getUserNmTbx() {
		return userNmTbx;
	}

	public WebElement getPwdTbx() {
		return pwdTbx;
	}

	public WebElement getPwdCopyTbx() {
		return pwdCopyTbx;
	}

	public WebElement getCreateUserLink() {
		return createUserLink;
	}
	
}
