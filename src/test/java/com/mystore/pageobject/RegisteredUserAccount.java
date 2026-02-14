package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisteredUserAccount {
	
	WebDriver ldriver;
	public RegisteredUserAccount(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements( rdriver, this);
	}

	@FindBy(xpath = "//b[text()]")
	WebElement user;
	
	public String getUserName() {
		String text = user.getText();
		return text;
	}
	
	
	
}
