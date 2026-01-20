package ratnadeepumak.drivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();

		// isDisplayed() - we can check display status of the element
		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println(logo.isDisplayed());

		// isEnabled() - we can check enable/disable status of the element/operational
		// element
		boolean status = driver.findElement(By.cssSelector(".search-box-text")).isEnabled();
		System.out.println(status);

		// isSelected()
		driver.findElement(By.id("gender-male")).click();
		boolean male_rd = driver.findElement(By.id("gender-male")).isSelected();
		System.out.println(male_rd);

		WebElement female_rd = driver.findElement(By.id("gender-female"));
		System.out.println(female_rd.isSelected());

		boolean newsletter = driver.findElement(By.cssSelector(".form-check-input")).isSelected();
		System.out.println(newsletter);
	}

}
