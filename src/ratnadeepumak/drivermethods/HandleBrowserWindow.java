package ratnadeepumak.drivermethods;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.findElement(By.xpath("//a[contains(text() ,'OrangeHRM, Inc')]")).click();

		Set<String> windowIds = driver.getWindowHandles();

		// Approach 1

//		List<String> windowList = new ArrayList<>(windowIds);
//		String parentWindowId = windowList.get(0);
//		String childWindowId = windowList.get(1);
//		
//		driver.switchTo().window(childWindowId);
//		System.out.println(driver.getTitle());
//		
//		driver.switchTo().window(parentWindowId);
//		System.out.println(driver.getTitle());

		// Approach 2
//		for(String winIds : windowIds) {
//			String title = driver.switchTo().window(winIds).getTitle();
//			
//			if(title.equalsIgnoreCase("OrangeHRM")) {
//				System.out.println(driver.getCurrentUrl());
//				driver.close();
//			}
//		}

		// Approach 3
		Iterator<String> it = windowIds.iterator();
		String parentWindowId = it.next();
		String childWindowId = it.next();

		driver.switchTo().window(childWindowId);
		System.out.println(driver.getCurrentUrl());
		driver.switchTo().window(parentWindowId);
		System.out.println(driver.getCurrentUrl());
	}

}
