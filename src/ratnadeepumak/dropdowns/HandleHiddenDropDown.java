package ratnadeepumak.dropdowns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleHiddenDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //
		// implicit wait

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		// driver.findElement(By.xpath("//div[@class='orangehrm-copyright-wrapper']/p[2]/a")).click();

		// explicit wait
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement userName = mywait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
		userName.sendKeys("Admin");
		WebElement password = mywait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		password.sendKeys("admin123");
		WebElement loginBtn = mywait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-button")));
		loginBtn.click();
		
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();

	}

}
