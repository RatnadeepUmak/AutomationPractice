package ratnadeepumak.dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		// Select option from the dropdown
		WebElement dropDownCountryEle = driver.findElement(By.id("country"));
		Select dropDownCountry = new Select(dropDownCountryEle);
		// dropDownCountry.selectByVisibleText("France");
		// dropDownCountry.selectByValue("uk");
		// dropDownCountry.selectByIndex(3);

		// capture the options count from the dropdown
		List<WebElement> options = dropDownCountry.getOptions(); // getOptions() return all the options from the
																	// dropdown as a WebElement
		System.out.println("Number of options persent in DropDown : " + options.size());

		// print all the options
		for (WebElement op : options) {
			System.out.println(op.getText());
		}

	}

}
