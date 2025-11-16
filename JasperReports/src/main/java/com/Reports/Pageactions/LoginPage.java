package com.Reports.Pageactions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	   
	   public LoginPage(WebDriver driver) {
		   this.driver=driver;
		   PageFactory.initElements(driver, this);
	     }
	   
	     @FindBy(xpath="//input[@id='username']")
	     private WebElement user;

	     @FindBy(xpath="//button[@id='login-button']")
	     private WebElement loginUser;

	     @FindBy(xpath ="//input[@id='password']")
	     private WebElement pass;

	     @FindBy(xpath="//button[@id='login-button']")
	     private WebElement login;

		
		public WebElement getUser() {
		 return user;
	     }
	     public WebElement getLoginUser() {
		 return loginUser;
	     }
	     public WebElement getPass() {
		 return pass;
	     }
	     public WebElement getLogin() {
		 return login;
	     }
}
