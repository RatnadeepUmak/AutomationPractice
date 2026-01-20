package ratnadeepumak.mouseactions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class HandlingDoubleClick {

	public static void main(String[] args) {
		
		ChromeOptions option = new ChromeOptions();
		option.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		driver.switchTo().frame("iframeResult");
		
		WebElement input1 = driver.findElement(By.id("field1"));
		input1.clear();
		input1.sendKeys("Welcome");
		
		WebElement input2 = driver.findElement(By.id("field2"));
		WebElement clickBtn = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Actions act = new Actions(driver);
		act.doubleClick(clickBtn).build().perform();
		
		String copyText = input2.getAttribute("value");
		
		if(copyText.equalsIgnoreCase("Welcome")) {
			System.out.println("Test is Passed");
		}else {
			System.out.println("Test is Failed");
		}

	}

}
