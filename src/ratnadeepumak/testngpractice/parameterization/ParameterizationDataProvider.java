package ratnadeepumak.testngpractice.parameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParameterizationDataProvider {

	WebDriver driver;

	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
	}

	@Test (dataProvider = "dp")
	public void loginApp(String email, String pwd) {
		WebElement userName = driver.findElement(By.id("userEmail"));
		userName.clear();
		userName.sendKeys(email);
		WebElement password = driver.findElement(By.id("userPassword"));
		password.clear();
		password.sendKeys(pwd);
		WebElement loginBtn = driver.findElement(By.xpath("//input[@name='login']"));
		loginBtn.click();
		WebElement logoutBtn = driver.findElement(By.xpath("//button[normalize-space()='Sign Out']"));
		logoutBtn.click();
	}
	
	
	@DataProvider (name ="dp")
	public Object[][] loginData() {
		Object data[][] = {
				{"ashuumak353@gmail.com", "Ashu@123"},
				{"ashu@gmail.com", "p123"},
				{"ratnadeepumak9@gmail.com", "Umak@123"},
				{"ok@gmail.com", "ok@1234"},
		};
		
		return data;
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
