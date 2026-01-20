package ratnadeepumak.drivermethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//div[@class='orangehrm-copyright-wrapper']/p[2]/a")).click();

		//driver.close(); --> close single browser window where the driver is focused.
		//driver.quit(); //--> close all the browser windows.  

	}

}
