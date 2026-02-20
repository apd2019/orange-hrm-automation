package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import base.DriverFactory;
import config.ConfigReader;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp() throws IOException {
		
		ConfigReader.LoadConfig();
		driver = DriverFactory.initDriver(ConfigReader.get("browser"));
		driver.get(ConfigReader.get("baseUrl"));
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			driver.quit();		
		}
		
	}
	
}
