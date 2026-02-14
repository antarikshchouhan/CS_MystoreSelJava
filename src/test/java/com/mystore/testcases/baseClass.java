package com.mystore.testcases;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.mystore.utilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseClass {
	
	ReadConfig readConfig = new ReadConfig();
	
	String url = readConfig.getBaseUrl();
	String browser = "chrome";
	
	public static WebDriver driver;
	@BeforeClass
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver(); 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
//@AfterClass	
	public void tearDown() throws Exception {
		driver.close();
		driver.quit();
	}
	
}
