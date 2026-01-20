package ratnadeepumak.autosuggetiondropdownstaticwebtable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAutoSuggestionDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("Selenium");
		
		List<WebElement> options = driver.findElements(By.xpath("//ul[@role=\"listbox\"]//li//div[@role=\"option\"]"));
		
		System.out.println(options.size());	
		
		for(int i = 0; i < options.size(); i++) {
			String searchName = options.get(i).getText();
			if(searchName.equalsIgnoreCase("Selenium")) {
				options.get(i).click();
				break;
			}
		}

	}

}
