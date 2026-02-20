package tests;

import org.testng.annotations.Test;

import pages.AdminPage;
import base.BaseTest;

public class AdminTest extends BaseTest{
	
	@Test
	public void addUserTest() {
		AdminPage adminPage = new AdminPage(driver);
	
		adminPage.navigateToAdminPage();
		adminPage.clickAddUser();
		adminPage.enterUsername("newuser12345");
		adminPage.clickSave();
	}
}
