package com.mystore.pageobject;

import java.nio.channels.SelectableChannel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountCreation {
	
	WebDriver ldriver;
	public AccountCreation(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements( rdriver, this);
	}

	@FindBy(id="id_gender1")
	WebElement mr;

	@FindBy(id="id_gender2")
	WebElement mrs;

	@FindBy(id="name")
	WebElement name;

	@FindBy(id="email")
	WebElement email;

	@FindBy(id="password")
	WebElement password;

	@FindBy(id="first_name")
	WebElement firstName;

	@FindBy(id="last_name")
	WebElement lastName;
	
	@FindBy(id="address1")
	WebElement address1;

	@FindBy(id="country")
	WebElement country;
	
	@FindBy(id="state")
	WebElement state;
	
	@FindBy(id="city")
	WebElement city;
	
	@FindBy(id="zipcode")
	WebElement zipcode;
	
	@FindBy(id="mobile_number")
	WebElement mobileNumber;

	
	@FindBy(how=How.XPATH, using="//button[text()='Create Account']")
	WebElement createAccount;
	
	@FindBy(xpath = "//a[@data-qa='continue-button']")
	WebElement createAccountContinue;
	
	public void selectGender() {
		mr.click();
	}
	
	public void enterPassword() {
		password.sendKeys("abc123");
	}
	
	public void enterFirstName() {
		firstName.sendKeys("Fname");
	}
	
	public void enterLastName() {
		lastName.sendKeys("Lname");
	}
	
	public void enterAddress() {
		address1.sendKeys("Address 11111");
	}
	
	public void enterCountry(String countryName) {
		Select selectCountry = new Select(country);
		selectCountry.selectByVisibleText(countryName);
	}
	 	
	public void enterState() {
		state.sendKeys("state");
	}
	
	public void enterCity() {
		city.sendKeys("city");
	}
		
	public void enterZipcode() {
		zipcode.sendKeys("Lname");
	}
	
	public void enterMobileNo() {
		mobileNumber.sendKeys("9999999999");
	}
	
	public void createAccount() {
		createAccount.click();
	}
	
	public void createAccountContinue() {
		createAccountContinue.click();
	}
	
	
	
}
