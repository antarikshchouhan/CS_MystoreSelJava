package com.mystore.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class MyAccount {
	WebDriver ldriver;
	public MyAccount(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements( rdriver, this);
	}
//Login data
	@FindBy(name="email")
	WebElement email;
	
	@FindBy(name="password")
	WebElement password;

	@FindBy(how = How.XPATH, using = "//button[@type='submit']")
	WebElement LoginBtn;

//Signup data
	@FindBy(name="name")
	WebElement name;
	
	@FindBy(how = How.XPATH, using = "//input[@data-qa='signup-email']")
	WebElement emailToSignup;

	@FindBy(how = How.XPATH, using = "//button[text()='Signup']")
	WebElement signUpBtn;

//Login methods

	public void enterEmail() {
		email.sendKeys("abc@abc.com");
	}
	public void enterPassword() {
		password.sendKeys("abc123");
	}
	public void Login() {
		LoginBtn.click();
	}
	
//	Signup Methods
	public void enterName() {
		name.sendKeys("Fname Lname");
	}
	
	public void enterEmailToSignup() {
		emailToSignup.sendKeys("abcxyz13@abc.com");
	}
	
	public void signupBtn() {
		signUpBtn.click();
	}
	

}
