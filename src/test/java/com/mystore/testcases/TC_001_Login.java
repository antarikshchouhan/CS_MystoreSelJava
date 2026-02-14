package com.mystore.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.mystore.pageobject.AccountCreation;
import com.mystore.pageobject.IndexPage;
import com.mystore.pageobject.MyAccount;
import com.mystore.pageobject.RegisteredUserAccount;

public class TC_001_Login extends baseClass{

	IndexPage ipage;
	MyAccount myAccount;
	
	@Test
	public void verifyRegistrationAndLogin() {
		driver.get(url);
		ipage = new IndexPage(driver);
		ipage.clickSignIn();
		
		myAccount = new MyAccount(driver);
		myAccount.enterName();
		myAccount.enterEmailToSignup();
		myAccount.signupBtn();
		AccountCreation accountCreation = new AccountCreation(driver);
		accountCreation.selectGender();
		accountCreation.enterPassword();
		accountCreation.enterFirstName();
		accountCreation.enterLastName();
		accountCreation.enterAddress();
		accountCreation.enterCountry("India");
		accountCreation.enterState();
		accountCreation.enterCity();
		accountCreation.enterZipcode();
		accountCreation.enterMobileNo();
		
		accountCreation.createAccount();
		accountCreation.createAccountContinue();
		
		
		RegisteredUserAccount account = new RegisteredUserAccount(driver);
		String userName = account.getUserName();
		System.out.println("userrrrrr "+userName);
		assertEquals(userName, "Fname Lname");
	}
}
