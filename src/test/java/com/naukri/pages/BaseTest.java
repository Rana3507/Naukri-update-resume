package com.naukri.pages;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.naukri.utilities.BrowserFactory;
import com.naukri.utilities.ConfigDataProviders;

public class BaseTest {

	public WebDriver driver;
	public ConfigDataProviders config= new ConfigDataProviders();
	
	@BeforeClass
	public void setUp()
	{
		driver=BrowserFactory.startApplication(driver,config.getBrowser(),config.getStagingUrl(),config.getUserName(),config.getPassWord());
	}
	
 @AfterClass
	public void tearDown()
	{
		BrowserFactory.quitBrowser(driver);
	}
}
