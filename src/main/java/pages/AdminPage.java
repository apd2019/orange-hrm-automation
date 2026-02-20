package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {
	private WebDriver driver;
	
	public AdminPage(WebDriver driver) {
		this.driver = driver;
	}
	
	
	private By adminMenu = By.xpath("//a/span[text()='Admin']");
	private By addBtn = By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']");
	private By userNameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
	private By saveBtn = By.xpath("//button[@type='submit']");
	
	public void navigateToAdminPage() {
		driver.findElement(adminMenu).click();
		
	}
	
	public void clickAddUser() {
		driver.findElement(addBtn).click();
	}
	
	public void enterUsername(String username) {
		driver.findElement(userNameField).sendKeys(username);
	}
	
	public void clickSave() {
		driver.findElement(saveBtn).click();
	}
}
