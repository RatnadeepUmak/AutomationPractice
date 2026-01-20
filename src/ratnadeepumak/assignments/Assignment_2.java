package ratnadeepumak.assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
		driver.manage().window().maximize();

		String month = "May";
		String date = "4";
		String year = "2000";

		WebElement dateInputBox = driver.findElement(By.id("dob"));
		dateInputBox.click();
		
		//Select month
		WebElement expectedMonth = driver.findElement(By.cssSelector(".ui-datepicker-month"));
		expectedMonth.click();
		Select monthPick = new Select(expectedMonth);
		monthPick.selectByVisibleText(month);
		
		//Select year
		WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		myWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-datepicker-year")));
		WebElement expectedYear = driver.findElement(By.className("ui-datepicker-year"));
		expectedYear.click();
		Select yearPick = new Select(expectedYear);
		yearPick.selectByVisibleText(year);

		//Select date
		List<WebElement> allDates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

		for (WebElement dates : allDates) {
			if (dates.getText().equals(date)) {
				dates.click();
				break;
			}
		}
	}

}
