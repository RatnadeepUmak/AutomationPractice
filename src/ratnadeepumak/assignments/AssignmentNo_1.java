package ratnadeepumak.assignments;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentNo_1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");

		// 1)Send key to search box
		WebElement inputTxt = driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		inputTxt.sendKeys("ashu");
		// 2)click on search button
		WebElement searchBtn = driver.findElement(By.cssSelector(".wikipedia-search-button"));
		searchBtn.click();

		// 3)count links
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By columnLinks = By.cssSelector("#Wikipedia1 a");
		myWait.until(ExpectedConditions.numberOfElementsToBeMoreThan(columnLinks, 1));
		List<WebElement> links = driver.findElements(columnLinks);
		int countOfLinks = links.size();
		System.out.println(countOfLinks);

		// 4)click on each link
		for (WebElement link : links) {
			link.click();
		}

		// 5)collect ids of each tab and close random tab
		Set<String> windowIds = driver.getWindowHandles();
		for (String windowId : windowIds) {
			String title = driver.switchTo().window(windowId).getTitle();
			System.out.println(title);
			if (title.equalsIgnoreCase("Wikipedia, the free encyclopedia")
					|| title.equalsIgnoreCase("ashu - Search results - Wikipedia")) {
				driver.close();
			}
		}

	}

}
