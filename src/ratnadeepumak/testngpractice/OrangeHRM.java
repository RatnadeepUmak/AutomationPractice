package ratnadeepumak.testngpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class OrangeHRM {
	
	WebDriver driver;
	
	@Test (priority = 1)
	public void openApplication() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	@Test (priority = 2)
	public void checkLogo() {
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		myWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("img[alt='company-branding']")));  
		boolean status = driver.findElement(By.cssSelector("img[alt='company-branding']")).isDisplayed();
		System.out.println("Logo is present : "+status);
	}
	
	@Test (priority = 3)
	public void loginApp() {
		WebElement userName = driver.findElement(By.name("username"));
		userName.clear();
		userName.sendKeys("Admin");
		
		WebElement password = driver.findElement(By.name("password"));
		password.clear();
		password.sendKeys("admin123");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	@Test (priority = 4)
	public void closeApplication() {
		driver.quit();
	}
}
