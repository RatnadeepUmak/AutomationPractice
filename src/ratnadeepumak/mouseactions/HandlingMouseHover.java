package ratnadeepumak.mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseHover {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/notebooks");
		driver.manage().window().maximize();
		
	  	WebElement hoverEle = driver.findElement(By.xpath("//div[@role='menuitem']//a[normalize-space()='Computers']"));
	  	
	  	Actions act = new Actions(driver);
	  	act.moveToElement(hoverEle).build().perform();
	  	
	  	WebElement innerHoverEle = driver.findElement(By.xpath("//a[@role='button'][normalize-space()='Desktops']"));
	  	
	  	act.moveToElement(innerHoverEle).click().build().perform();
	}

}
