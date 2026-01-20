package ratnadeepumak.javasecripexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollPage {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//1) Scroll down page by pixel number
//		js.executeScript("window.scrollBy(0,1500)", "");
//		System.out.println(js.executeScript("return window.pageYOffset;"));

		//2) Scroll the page till element is visible
//		WebElement targetEle = driver.findElement(By.xpath("//h2[text() ='Community poll']"));
//		js.executeScript("arguments[0].scrollIntoView()", targetEle);
//		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//3) Scroll page till end of the page
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//4)
		js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
	}

}
