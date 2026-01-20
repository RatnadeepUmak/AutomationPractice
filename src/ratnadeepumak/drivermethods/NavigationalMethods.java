package ratnadeepumak.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalMethods {

	public static void main(String[] args) throws MalformedURLException {
		WebDriver driver = new ChromeDriver();

		// driver.get("https://demo.nopcommerce.com/register"); // accepts URL in string
		// format only

		// driver.navigate().to("https://demo.nopcommerce.com/register");
		// accepts URL in the string format and URL in Object format
		// URL myUrl = new URL("https://demo.nopcommerce.com/register");
		// driver.navigate().to(myUrl);

		driver.navigate().to("https://demo.nopcommerce.com/register");
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());

		driver.navigate().refresh();

	}

}
