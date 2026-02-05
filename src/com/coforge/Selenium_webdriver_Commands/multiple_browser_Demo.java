package com.coforge.Selenium_webdriver_Commands;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class multiple_browser_Demo {
	WebDriver driver;
	String ChromeBaseUrl = "https://www.selenium.dev/downloads/";
	String FireFoxBaseUrl = "https://www.hollandandbarrett.com/";
	String EdgeBaseUrl = "https://testng.org/";
	@Test(priority=2)
    public void ChromeTest() {
		ChromeDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "Downloads | Selenium";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
		
	}
	
	
	
	@Test(priority=1)
	public void FirefoxTest() {
		FirefoxDriver driver = new FirefoxDriver();
		driver = new FirefoxDriver();
		driver.get(FireFoxBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}
	
	

	@Test(priority=0)
	public void firefoxTest() {
		EdgeDriver driver = new EdgeDriver();
		driver = new EdgeDriver();
		driver.get(EdgeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedTitle = "TestNG Documentation";
		String actualTitle = driver.getTitle();
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
		System.out.println("Current url:" + url);
		System.out.println("Url Length:" + urlLength);
		
		if (actualTitle.equals(expectedTitle)) {
			System.out.println("Title matched: Test script passed: did a wonderful job......!");
			
		} else {
			System.out.println("wrong URL");
		}
		String actualUrl = url;
		String expectedUrl = driver.getCurrentUrl();
		
		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched : Test script passed : did a wonderful job");
		} else {
			System.out.println("Url not matched : Test script failed : did job");
		}
		driver.quit();
	}

	

}
