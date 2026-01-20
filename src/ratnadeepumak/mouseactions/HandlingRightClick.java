package ratnadeepumak.mouseactions;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingRightClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();
		
		WebElement rightClickEle = driver.findElement(By.cssSelector(".context-menu-one"));
		
		Actions act = new Actions(driver);
		act.contextClick(rightClickEle).build().perform();
		
		driver.findElement(By.xpath("//span[normalize-space()='Edit']")).click();
		
		Alert validate = driver.switchTo().alert();
		validate.accept();
		
		driver.switchTo().defaultContent();
		act.contextClick(rightClickEle).build().perform();
		

	}

}
