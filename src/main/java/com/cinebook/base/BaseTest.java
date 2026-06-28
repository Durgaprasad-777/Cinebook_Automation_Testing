package com.cinebook.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	public static WebDriver driver;
	public static Properties prop;
	
	public BaseTest() {
		try {
			prop= new Properties();
			FileInputStream ip= new FileInputStream("src/test/resources/config.properties");
			prop.load(ip);
		}
		catch(IOException e){
			System.err.println("Could not load config.properties file");
		}
	}
	
	@BeforeClass
	public void setUp() {
		String browser= prop.getProperty("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(prop.getProperty("implicit_wait","10"))));
		driver.get(prop.getProperty("url"));
	}
	
	@AfterClass(alwaysRun=true)
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
