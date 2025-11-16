package com.Reports.Pageactions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	 public static  WebDriver driver;
     public HomePage(WebDriver driver) {
    	 try {
			HomePage.driver=driver;
			PageFactory.initElements(driver, this);
		} catch (Exception e) {
			e.printStackTrace();
		}
  	   
     }
     
     @FindBy(xpath="//*[text()='Zoya Karol']")
     private WebElement RoomName;
     
	   public WebElement getRoomName() {
		return RoomName;
	   }
}
