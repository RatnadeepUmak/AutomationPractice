package ratnadeepumak.drivermethods;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// get(url) - opens the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// getTitle() - returns title of the page
		System.out.println(driver.getTitle());

		// getCurrentUrl() - return URL of the page
		System.out.println(driver.getCurrentUrl());

		// getPageSource - returns source code of the page
		// System.out.println(driver.getPageSource());

		// getWindowHandle() - return ID of the single Browser window
		String id = driver.getWindowHandle();
		System.out.println("Window ID :" + id);

		// getWindowHandles() - We can access these methods through webdriver instance
		driver.findElement(By.xpath("//div[@class='orangehrm-copyright-wrapper']/p[2]/a")).click();

		Set<String> windowsIds = driver.getWindowHandles();
		System.out.println(windowsIds);
//		Iterator<String> it = windowsIds.iterator();
//		String parentWindow = it.next();

	}

}
