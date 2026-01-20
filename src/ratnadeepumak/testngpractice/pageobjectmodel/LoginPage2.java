package ratnadeepumak.testngpractice.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	WebDriver driver;

	// Constructor
	public LoginPage2(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Locators

	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement userName_loc;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password_loc;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement login_loc;

	// Actions
	public void setUserName(String user) {
		userName_loc.sendKeys(user);
	}

	public void setPassword(String pwd) {
		password_loc.sendKeys(pwd);

	}

	public void clickLogin() {
		login_loc.click();
	}
}
