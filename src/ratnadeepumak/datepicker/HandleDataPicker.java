package ratnadeepumak.datepicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleDataPicker {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		String month = "March";
		String date = "13";
		String year = "2026";

		WebElement dateInputBox = driver.findElement(By.cssSelector("input[id='datepicker']"));
		dateInputBox.click();

		// Select month and year
		while (true) {
			String expectedMonth = driver.findElement(By.className("ui-datepicker-month")).getText();
			String expectedYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

			if (expectedMonth.equals(month) && expectedYear.equals(year)) {
				break;
			}

			driver.findElement(By.cssSelector(".ui-datepicker-next ")).click();// next button
		}

		// Select date
		List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//td//a"));
		for (WebElement dates : allDates) {
			if (dates.getText().equals(date)) {
				dates.click();
				break;
			}
		}

		System.out.println(dateInputBox.getAttribute("value"));

	}

}
