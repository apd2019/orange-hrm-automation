package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import config.ConfigReader;
import pages.DashboardPage;
import pages.LoginPages;
import base.BaseTest;

public class LoginTest extends BaseTest{
	@Test
	public void verifyValidLogin(){
		LoginPages login = new LoginPages(driver);
		login.login(ConfigReader.get("username"), ConfigReader.get("password"));
		DashboardPage dashboard = new DashboardPage(driver);
		Assert.assertTrue(dashboard.isDashboardDisplayed());
				
	}
}
