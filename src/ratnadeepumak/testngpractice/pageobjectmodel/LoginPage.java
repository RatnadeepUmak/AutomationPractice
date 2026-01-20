package ratnadeepumak.testngpractice.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	// Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	// Locators
	By userName_loc = By.xpath("//input[@placeholder='Username']");
	By password_loc = By.xpath("//input[@placeholder='Password']");
	By login_loc = By.xpath("//button[normalize-space()='Login']");

	// Actions
	public void setUserName(String user) {
		driver.findElement(userName_loc).sendKeys(user);
		;
	}

	public void setPassword(String pwd) {
		driver.findElement(password_loc).sendKeys(pwd);
		;
	}

	public void clickLogin() {
		driver.findElement(login_loc).click();
		;
	}

}