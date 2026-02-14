package com.mystore.pageobject;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class IndexPage {
WebDriver ldriver;
	public IndexPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements( rdriver, this);
	}
	
	@FindBy(how = How.XPATH, using = "//a[text()=' Signup / Login']")
	WebElement signIn;
	
	public void clickSignIn() {
		signIn.click();
	}
	
	
	
	
}
