package com.selenium.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskListPage {
	@FindBy(xpath="//div[text()='Add New']")
	private WebElement addNewBtn;
	
	@FindBy(xpath="//div[text()='+ New Customer']")
	private WebElement addNewCustomer;
	
	@FindBy(id="customerLightBox_nameField")
	private WebElement custName;
	
	@FindBy(id="customerLightBox_descriptionField")
	private WebElement custDesc;
	
	@FindBy(xpath="//span[contains(text(),'Create Customer')]")
	private WebElement createCust;
	
	@FindBy(className="innerHtml")
	private WebElement confirmationMsg;

	//delete customer
	@FindBy(xpath="//input[@placeholder='Start typing name ...']")
	private WebElement serachBox;
	

	@FindBy(className="//span[@class='highlightToken']/../..//div[@class='editButton available']")
	private WebElement settingsBtn;
	

	@FindBy(className="//div[contains(@class,'edit_customer_sliding_panel')]//div[text()='ACTIONS']")
	private WebElement actionsBtn;

	@FindBy(className="//div[contains(@class,'edit_customer_sliding_panel')]//div[text()='Delete']")
	private WebElement deleteBtn;

	@FindBy(className="//span[text()='Delete permanently']")
	private WebElement deletePermanently;

	public TaskListPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}

	public WebElement getAddNewBtn() {
		return addNewBtn;
	}

	public WebElement getAddNewCustomer() {
		return addNewCustomer;
	}

	public WebElement getCustName() {
		return custName;
	}

	public WebElement getCustDesc() {
		return custDesc;
	}

	public WebElement getCreateCust() {
		return createCust;
	}
	
	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}

	//getters for delete customer
	public WebElement getSerachBox() {
		return serachBox;
	}

	public WebElement getSettingsBtn() {
		return settingsBtn;
	}

	public WebElement getActionsBtn() {
		return actionsBtn;
	}

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public WebElement getDeletePermanently() {
		return deletePermanently;
	}
	
	
	
}
