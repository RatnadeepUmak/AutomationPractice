package ratnadeepumak.screenshot;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTesting {

	public static void main(String[] args) {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--headless=new");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		
		String url = driver.getCurrentUrl();
		if(url.equalsIgnoreCase("https://demo.nopcommerce.com/")) {
			System.out.println("Test Passed");
		}else {
			System.out.println("Test Failed");
		}

	}

}
