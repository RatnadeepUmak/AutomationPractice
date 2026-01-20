package ratnadeepumak.screenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScreenShots {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//1)Full Page ScreenShot
//		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
//		File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\fullPage.png");
//		sourceFile.renameTo(targetFile);
//		
		//2)Capture screenshot of specific area of the page
		WebElement specificArea = driver.findElement(By.cssSelector(".product-grid "));
		File sourceFile = specificArea.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\screenshots\\productsPage.png");
		sourceFile.renameTo(targetFile);

	}

}
