package com.mystore.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {
	Properties properties;
	String path = "E:\\Workspace12oct2025\\MyStoreV1\\configurations\\config.properties";

	public ReadConfig() {
		
		try {
			properties = new Properties();
			FileInputStream fis = new FileInputStream(path);
			
			properties.load(fis);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String getBaseUrl() {
		String value = properties.getProperty("baseUrl");
		if (value!=null){
			return value;
		}
		else
			throw new RuntimeException("url is nulllll");
		}
		
	

}
